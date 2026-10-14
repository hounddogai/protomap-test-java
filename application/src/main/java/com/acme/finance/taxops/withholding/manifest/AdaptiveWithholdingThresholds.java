package com.acme.finance.taxops.withholding.manifest;

public final class AdaptiveWithholdingThresholds {
    private AdaptiveWithholdingThresholds() {}

    /** Starts a adaptive withholding threshold in status open. */
    public static AdaptiveWithholdingThreshold newAdaptiveWithholdingThreshold(String code, String title) {
        return new AdaptiveWithholdingThreshold(code, title, 0, 0, "", 0, AdaptiveWithholdingThresholdStatus.OPEN);
    }
}
