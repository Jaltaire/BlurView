package eightbitlab.com.blurview;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class SnapshotScaleTest {
    private static final float precision = 1e-4f;

    @ParameterizedTest
    @CsvSource({"96,4", "96,8", "64,1", "16,4", "16,0.5", "2.5,4", "0,4"})
    void keeps_full_size_when_not_downscaling(float blurRadius, float scaleFactor) {
        assertEquals(new SnapshotScale(1f, blurRadius), SnapshotScale.of(blurRadius, scaleFactor, false));
    }

    @ParameterizedTest
    @CsvSource({"96,1", "96,0.5", "16,1"})
    void keeps_full_size_when_scale_factor_does_not_downscale(float blurRadius, float scaleFactor) {
        assertEquals(new SnapshotScale(1f, blurRadius), SnapshotScale.of(blurRadius, scaleFactor, true));
    }

    @ParameterizedTest
    @CsvSource({"96,4", "96,8", "64,2", "16,4", "8,4", "200,16"})
    void downscales_by_scale_factor(float blurRadius, float scaleFactor) {
        assertEquals(scaleFactor, SnapshotScale.of(blurRadius, scaleFactor, true).scale);
    }

    @ParameterizedTest
    @CsvSource({"96,4", "96,8", "64,2", "16,4", "8,4", "200,16", "2.7,4"})
    void blurs_the_downscaled_recording_as_strongly_as_the_full_size_recording(float blurRadius, float scaleFactor) {
        SnapshotScale scaled = SnapshotScale.of(blurRadius, scaleFactor, true);
        float sigmaOnScreen = SnapshotScale.sigma(scaled.blurRadius) * scaled.scale;
        assertEquals(SnapshotScale.sigma(blurRadius), sigmaOnScreen, precision * blurRadius + precision);
    }

    @Test
    void blur_radius_96_at_scale_factor_4_becomes_23_35() {
        assertEquals(23.3505f, SnapshotScale.of(96f, 4f, true).blurRadius, precision);
    }

    @ParameterizedTest
    @CsvSource({"0,4", "1,4", "2.5,4", "2.598,4", "0.5,2"})
    void keeps_full_size_when_the_downscaled_radius_is_not_positive(float blurRadius, float scaleFactor) {
        assertEquals(new SnapshotScale(1f, blurRadius), SnapshotScale.of(blurRadius, scaleFactor, true));
    }

    @Test
    void downscales_just_above_the_smallest_radius() {
        SnapshotScale scaled = SnapshotScale.of(2.61f, 4f, true);
        assertEquals(4f, scaled.scale);
        assertTrue(scaled.blurRadius > 0f);
    }
}
