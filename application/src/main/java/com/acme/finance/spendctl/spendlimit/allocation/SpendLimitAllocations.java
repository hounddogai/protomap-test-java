package com.acme.finance.spendctl.spendlimit.allocation;

public final class SpendLimitAllocations {
    private SpendLimitAllocations() {}

    /** Starts a spend limit allocation in status open. */
    public static SpendLimitAllocation newSpendLimitAllocation(String code, String name) {
        return new SpendLimitAllocation(code, name, false, 0, 0, 0, SpendLimitAllocationStatus.OPEN);
    }
}
