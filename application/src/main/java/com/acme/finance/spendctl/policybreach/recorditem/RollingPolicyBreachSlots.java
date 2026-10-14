package com.acme.finance.spendctl.policybreach.recorditem;

public final class RollingPolicyBreachSlots {
    private RollingPolicyBreachSlots() {}

    /** Starts a rolling policy breach slot in status open. */
    public static RollingPolicyBreachSlot newRollingPolicyBreachSlot(String code, String title) {
        return new RollingPolicyBreachSlot(code, title, 0.0, 0, 0, RollingPolicyBreachSlotStatus.OPEN);
    }
}
