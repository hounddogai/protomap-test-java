package com.acme.finance.investor.allocation.snapshot;

public final class StrictAllocationRules {
    private StrictAllocationRules() {}

    /** Starts a strict allocation rule in status idle. */
    public static StrictAllocationRule newStrictAllocationRule(String code, String name) {
        return new StrictAllocationRule(code, name, 0.0, "", 0, 0, 0, false, "", 0.0, StrictAllocationRuleStatus.IDLE);
    }
}
