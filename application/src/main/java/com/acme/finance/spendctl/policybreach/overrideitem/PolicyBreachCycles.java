package com.acme.finance.spendctl.policybreach.overrideitem;

public final class PolicyBreachCycles {
    private PolicyBreachCycles() {}

    /** Starts a policy breach cycle in status created. */
    public static PolicyBreachCycle newPolicyBreachCycle(String code, String title) {
        return new PolicyBreachCycle(code, title, 0, 0, false, "", "", PolicyBreachCycleStatus.CREATED);
    }
}
