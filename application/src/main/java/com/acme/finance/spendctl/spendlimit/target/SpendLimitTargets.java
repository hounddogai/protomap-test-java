package com.acme.finance.spendctl.spendlimit.target;

public final class SpendLimitTargets {
    private SpendLimitTargets() {}

    /** Starts a spend limit target in status draft. */
    public static SpendLimitTarget newSpendLimitTarget(String code, String label) {
        return new SpendLimitTarget(code, label, 0.0, 0, 0, "", "", SpendLimitTargetStatus.DRAFT);
    }
}
