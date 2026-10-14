package com.acme.finance.credit.covenant.template;

public final class AdaptiveCovenantBaselines {
    private AdaptiveCovenantBaselines() {}

    /** Starts a adaptive covenant baseline in status proposed. */
    public static AdaptiveCovenantBaseline newAdaptiveCovenantBaseline(String code, String title) {
        return new AdaptiveCovenantBaseline(
                code,
                title,
                0.0,
                0,
                "",
                "",
                0,
                0,
                "",
                AdaptiveCovenantBaselineStatus.PROPOSED);
    }
}
