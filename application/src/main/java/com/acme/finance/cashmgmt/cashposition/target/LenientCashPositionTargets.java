package com.acme.finance.cashmgmt.cashposition.target;

public final class LenientCashPositionTargets {
    private LenientCashPositionTargets() {}

    /** Starts a lenient cash position target in status planned. */
    public static LenientCashPositionTarget newLenientCashPositionTarget(String code, String label) {
        return new LenientCashPositionTarget(code, label, "", 0.0, 0, 0, 0, LenientCashPositionTargetStatus.PLANNED);
    }
}
