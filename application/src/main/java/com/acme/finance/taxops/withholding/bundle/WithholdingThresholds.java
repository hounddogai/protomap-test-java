package com.acme.finance.taxops.withholding.bundle;

public final class WithholdingThresholds {
    private WithholdingThresholds() {}

    /** Starts a withholding threshold in status planned. */
    public static WithholdingThreshold newWithholdingThreshold(String code, String label) {
        return new WithholdingThreshold(code, label, "", false, 0.0, 0.0, 0.0, 0, WithholdingThresholdStatus.PLANNED);
    }
}
