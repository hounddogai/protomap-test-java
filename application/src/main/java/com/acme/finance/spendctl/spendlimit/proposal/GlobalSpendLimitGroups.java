package com.acme.finance.spendctl.spendlimit.proposal;

public final class GlobalSpendLimitGroups {
    private GlobalSpendLimitGroups() {}

    /** Starts a global spend limit group in status proposed. */
    public static GlobalSpendLimitGroup newGlobalSpendLimitGroup(String code, String label) {
        return new GlobalSpendLimitGroup(code, label, 0.0, 0.0, 0, GlobalSpendLimitGroupStatus.PROPOSED);
    }
}
