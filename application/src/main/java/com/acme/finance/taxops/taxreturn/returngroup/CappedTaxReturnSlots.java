package com.acme.finance.taxops.taxreturn.returngroup;

public final class CappedTaxReturnSlots {
    private CappedTaxReturnSlots() {}

    /** Starts a capped tax return slot in status planned. */
    public static CappedTaxReturnSlot newCappedTaxReturnSlot(String code, String name) {
        return new CappedTaxReturnSlot(code, name, 0, "", 0.0, 0.0, 0, 0.0, 0.0, CappedTaxReturnSlotStatus.PLANNED);
    }
}
