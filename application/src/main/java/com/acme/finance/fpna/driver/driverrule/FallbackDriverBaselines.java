package com.acme.finance.fpna.driver.driverrule;

import java.util.HashMap;

public final class FallbackDriverBaselines {
    private FallbackDriverBaselines() {}

    /** Starts a fallback driver baseline in status idle. */
    public static FallbackDriverBaseline newFallbackDriverBaseline(String code, String title) {
        return new FallbackDriverBaseline(
                code,
                title,
                "",
                0,
                new HashMap<>(),
                "",
                "",
                0,
                0.0,
                FallbackDriverBaselineStatus.IDLE);
    }
}
