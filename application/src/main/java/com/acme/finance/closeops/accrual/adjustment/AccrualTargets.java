package com.acme.finance.closeops.accrual.adjustment;

public final class AccrualTargets {
    private AccrualTargets() {}

    /** Starts a accrual target in status proposed. */
    public static AccrualTarget newAccrualTarget(String code, String title) {
        return new AccrualTarget(code, title, false, "", 0, "", "", 0.0, 0, 0, 0.0, AccrualTargetStatus.PROPOSED);
    }
}
