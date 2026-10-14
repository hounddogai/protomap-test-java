package com.acme.finance.spendctl.policybreach.overrideitem;

public final class PolicyBreachSlots {
    private PolicyBreachSlots() {}

    /** Starts a policy breach slot in status new. */
    public static PolicyBreachSlot newPolicyBreachSlot(String code, String name) {
        return new PolicyBreachSlot(code, name, 0, "", 0, "", "", PolicyBreachSlotStatus.NEW);
    }
}
