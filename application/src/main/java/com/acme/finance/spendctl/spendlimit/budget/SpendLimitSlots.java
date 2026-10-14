package com.acme.finance.spendctl.spendlimit.budget;

public final class SpendLimitSlots {
    private SpendLimitSlots() {}

    /** Starts a spend limit slot in status planned. */
    public static SpendLimitSlot newSpendLimitSlot(String code, String label) {
        return new SpendLimitSlot(code, label, 0, "", false, "", 0, 0.0, SpendLimitSlotStatus.PLANNED);
    }
}
