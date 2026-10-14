package com.acme.finance.closeops.accrual.quota;

public final class StrictAccrualTargets {
    private StrictAccrualTargets() {}

    /** Starts a strict accrual target in status open. */
    public static StrictAccrualTarget newStrictAccrualTarget(String code, String title) {
        return new StrictAccrualTarget(code, title, 0, 0.0, 0, 0.0, 0, 0.0, 0, "", StrictAccrualTargetStatus.OPEN);
    }
}
