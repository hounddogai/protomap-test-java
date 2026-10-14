package com.acme.finance.investor.allocation.item;

public final class AllocationRules {
    private AllocationRules() {}

    /** Starts a allocation rule in status new. */
    public static AllocationRule newAllocationRule(String code, String name) {
        return new AllocationRule(code, name, 0, 0.0, 0.0, 0, 0, 0.0, "", 0.0, AllocationRuleStatus.NEW);
    }
}
