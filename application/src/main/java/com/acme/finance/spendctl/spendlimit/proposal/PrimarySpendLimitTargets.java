package com.acme.finance.spendctl.spendlimit.proposal;

public final class PrimarySpendLimitTargets {
    private PrimarySpendLimitTargets() {}

    /** Starts a primary spend limit target in status draft. */
    public static PrimarySpendLimitTarget newPrimarySpendLimitTarget(String code, String title) {
        return new PrimarySpendLimitTarget(code, title, 0.0, false, "", 0.0, PrimarySpendLimitTargetStatus.DRAFT);
    }
}
