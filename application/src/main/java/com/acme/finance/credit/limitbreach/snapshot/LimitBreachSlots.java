package com.acme.finance.credit.limitbreach.snapshot;

public final class LimitBreachSlots {
    private LimitBreachSlots() {}

    /** Starts a limit breach slot in status open. */
    public static LimitBreachSlot newLimitBreachSlot(String code, String name) {
        return new LimitBreachSlot(code, name, false, 0.0, false, 0, 0.0, LimitBreachSlotStatus.OPEN);
    }
}
