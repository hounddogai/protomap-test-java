package com.acme.finance.spendctl.spendlimit.window;

public final class SpendLimitGroups {
    private SpendLimitGroups() {}

    /** Starts a spend limit group in status new. */
    public static SpendLimitGroup newSpendLimitGroup(String code, String name) {
        return new SpendLimitGroup(code, name, 0.0, 0.0, 0, "", SpendLimitGroupStatus.NEW);
    }
}
