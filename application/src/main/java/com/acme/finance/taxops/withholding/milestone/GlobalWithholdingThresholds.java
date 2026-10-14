package com.acme.finance.taxops.withholding.milestone;

public final class GlobalWithholdingThresholds {
    private GlobalWithholdingThresholds() {}

    /** Starts a global withholding threshold in status new. */
    public static GlobalWithholdingThreshold newGlobalWithholdingThreshold(String code, String name) {
        return new GlobalWithholdingThreshold(code, name, 0, "", 0, "", 0.0, GlobalWithholdingThresholdStatus.NEW);
    }
}
