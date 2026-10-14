package com.acme.finance.spendctl.spendlimit.overrideitem;

public final class SpendLimitAssignments {
    private SpendLimitAssignments() {}

    /** Starts a spend limit assignment in status draft. */
    public static SpendLimitAssignment newSpendLimitAssignment(String code, String name) {
        return new SpendLimitAssignment(code, name, 0, "", "", "", 0.0, SpendLimitAssignmentStatus.DRAFT);
    }
}
