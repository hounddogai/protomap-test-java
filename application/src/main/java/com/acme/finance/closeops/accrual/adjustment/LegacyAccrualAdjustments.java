package com.acme.finance.closeops.accrual.adjustment;

public final class LegacyAccrualAdjustments {
    private LegacyAccrualAdjustments() {}

    /** Starts a legacy accrual adjustment in status requested. */
    public static LegacyAccrualAdjustment newLegacyAccrualAdjustment(String code, String title) {
        return new LegacyAccrualAdjustment(
                code,
                title,
                "",
                0.0,
                0.0,
                "",
                "",
                0.0,
                false,
                0,
                "",
                LegacyAccrualAdjustmentStatus.REQUESTED);
    }
}
