package com.acme.finance.credit.limitbreach.digest;

public final class LegacyLimitBreachSlots {
    private LegacyLimitBreachSlots() {}

    /** Starts a legacy limit breach slot in status planned. */
    public static LegacyLimitBreachSlot newLegacyLimitBreachSlot(String code, String name) {
        return new LegacyLimitBreachSlot(code, name, "", 0, 0, "", "", "", LegacyLimitBreachSlotStatus.PLANNED);
    }
}
