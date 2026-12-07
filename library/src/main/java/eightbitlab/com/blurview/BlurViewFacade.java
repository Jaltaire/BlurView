package eightbitlab.com.blurview;

import android.graphics.drawable.Drawable;

import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;

public interface BlurViewFacade {

    /**
     * Enables/disables the blur. Enabled by default
     *
     * @param enabled true to enable, false otherwise
     * @return {@link BlurViewFacade}
     */
    BlurViewFacade setBlurEnabled(boolean enabled);

    /**
     * Can be used to stop blur auto update or resume if it was stopped before.
     * Enabled by default.
     *
     * @return {@link BlurViewFacade}
     */
    BlurViewFacade setBlurAutoUpdate(boolean enabled);

    /**
     * @param frameClearDrawable sets the drawable to draw before view hierarchy.
     *                           Can be used to draw Activity's window background if your root layout doesn't provide any background
     *                           Optional, by default frame is cleared with a transparent color.
     * @return {@link BlurViewFacade}
     */
    BlurViewFacade setFrameClearDrawable(@Nullable Drawable frameClearDrawable);

    /**
     * @param radius sets the blur radius. The real blur radius is radius * scaleFactor.
     *               Default value is {@link BlurController#DEFAULT_BLUR_RADIUS}
     * @return {@link BlurViewFacade}
     */
    BlurViewFacade setBlurRadius(float radius);

    /**
     * Sets the color overlay to be drawn on top of blurred content
     *
     * @param overlayColor int color
     * @return {@link BlurViewFacade}
     */
    BlurViewFacade setOverlayColor(@ColorInt int overlayColor);

    /**
     * On API 31+, downscales the view snapshot by the scale factor before blurring it,
     * as BlurView always does below API 31. The blur radius is adjusted to keep the same blur strength.
     * Disabled by default, in which case the snapshot is recorded at full size and only RenderEffect's
     * own downscaling applies.
     * <p>
     * Recording fewer pixels makes each frame cheaper to blur, which helps when the blurred content
     * changes every frame. The trade-off is precision: fine detail moving under the BlurView can shimmer,
     * because it is sampled on a coarser grid, so a smaller scale factor gives less flickering.
     * Has no effect below API 31.
     *
     * @param enabled true to downscale the snapshot on API 31+, false to record it at full size
     * @return {@link BlurViewFacade}
     */
    BlurViewFacade setDownscaleSnapshot(boolean enabled);
}
