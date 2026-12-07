package eightbitlab.com.blurview;

import java.util.Objects;

/**
 * The scale at which {@link RenderNodeBlurController} records the BlurTarget,
 * and the RenderEffect radius that blurs the recording at that scale as strongly as the full-size radius
 * blurs the full-size recording.
 * <p>
 * RenderEffect turns a radius into a Gaussian sigma as {@code sigma = 0.57735 * radius + 0.5}.
 * A recording downscaled by a factor needs the sigma divided by that factor to give the same blur once it is
 * drawn back at full size. When that sigma is too small for a positive radius, the recording stays at full size.
 */
final class SnapshotScale {

    private static final float RADIUS_TO_SIGMA = 0.57735f;
    private static final float SIGMA_OFFSET = 0.5f;

    final float scale;
    final float blurRadius;

    SnapshotScale(float scale, float blurRadius) {
        this.scale = scale;
        this.blurRadius = blurRadius;
    }

    /**
     * @param blurRadius  the RenderEffect radius for a full-size recording
     * @param scaleFactor the factor to downscale the recording by
     * @param downscale   whether the recording should be downscaled at all
     */
    static SnapshotScale of(float blurRadius, float scaleFactor, boolean downscale) {
        if (!downscale || scaleFactor <= 1f) {
            return new SnapshotScale(1f, blurRadius);
        }
        float scaledRadius = (sigma(blurRadius) / scaleFactor - SIGMA_OFFSET) / RADIUS_TO_SIGMA;
        if (scaledRadius <= 0f) {
            return new SnapshotScale(1f, blurRadius);
        }
        return new SnapshotScale(scaleFactor, scaledRadius);
    }

    static float sigma(float blurRadius) {
        return RADIUS_TO_SIGMA * blurRadius + SIGMA_OFFSET;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        SnapshotScale that = (SnapshotScale) o;
        return Float.compare(scale, that.scale) == 0 && Float.compare(blurRadius, that.blurRadius) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(scale, blurRadius);
    }

    @Override
    public String toString() {
        return "SnapshotScale{" +
                "scale=" + scale +
                ", blurRadius=" + blurRadius +
                '}';
    }
}
