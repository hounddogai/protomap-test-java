package com.acme.finance.revrec.standaloneprice.window;

import java.util.ArrayList;

public final class AdaptiveStandalonePriceWindows {
    private AdaptiveStandalonePriceWindows() {}

    /** Starts a adaptive standalone price window in status planned. */
    public static AdaptiveStandalonePriceWindow newAdaptiveStandalonePriceWindow(String code, String title) {
        return new AdaptiveStandalonePriceWindow(
                code,
                title,
                "",
                "",
                0,
                0.0,
                new ArrayList<>(),
                0.0,
                0,
                0.0,
                AdaptiveStandalonePriceWindowStatus.PLANNED);
    }
}
