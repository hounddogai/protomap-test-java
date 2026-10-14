package com.acme.finance.taxops.withholding.adjustment;

public final class StrictWithholdingAdjustments {
    private StrictWithholdingAdjustments() {}

    /** Starts a strict withholding adjustment in status planned. */
    public static StrictWithholdingAdjustment newStrictWithholdingAdjustment(String code, String label) {
        return new StrictWithholdingAdjustment(
                code,
                label,
                "",
                0.0,
                0.0,
                "",
                "",
                "",
                StrictWithholdingAdjustmentStatus.PLANNED);
    }
}
