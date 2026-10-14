package com.acme.finance.closeops.accrual.notice;

public final class AccrualAdjustments {
    private AccrualAdjustments() {}

    /** Starts a accrual adjustment in status planned. */
    public static AccrualAdjustment newAccrualAdjustment(String code, String name) {
        return new AccrualAdjustment(
                code,
                name,
                0.0,
                false,
                "",
                0,
                false,
                0.0,
                0.0,
                0,
                AccrualAdjustmentStatus.PLANNED);
    }
}
