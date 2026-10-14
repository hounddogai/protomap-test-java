package com.acme.finance.fpna.variance.cycle;

public final class VarianceAdjustments {
    private VarianceAdjustments() {}

    /** Starts a variance adjustment in status draft. */
    public static VarianceAdjustment newVarianceAdjustment(String code, String title) {
        return new VarianceAdjustment(code, title, 0.0, 0.0, 0.0, "", "", 0, VarianceAdjustmentStatus.DRAFT);
    }
}
