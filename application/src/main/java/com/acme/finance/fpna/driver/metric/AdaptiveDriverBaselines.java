package com.acme.finance.fpna.driver.metric;

public final class AdaptiveDriverBaselines {
    private AdaptiveDriverBaselines() {}

    /** Starts a adaptive driver baseline in status new. */
    public static AdaptiveDriverBaseline newAdaptiveDriverBaseline(String code, String label) {
        return new AdaptiveDriverBaseline(
                code,
                label,
                false,
                0.0,
                "",
                0,
                0.0,
                false,
                "",
                AdaptiveDriverBaselineStatus.NEW);
    }
}
