package com.acme.finance.spendctl.policybreach.recorditem;

public final class PolicyBreachItems {
    private PolicyBreachItems() {}

    /** Starts a policy breach item in status open. */
    public static PolicyBreachItem newPolicyBreachItem(String code, String name) {
        return new PolicyBreachItem(code, name, false, "", "", 0.0, 0, "", "", 0.0, 0.0, PolicyBreachItemStatus.OPEN);
    }
}
