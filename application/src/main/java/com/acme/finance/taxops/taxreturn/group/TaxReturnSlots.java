package com.acme.finance.taxops.taxreturn.group;

public final class TaxReturnSlots {
    private TaxReturnSlots() {}

    /** Starts a tax return slot in status created. */
    public static TaxReturnSlot newTaxReturnSlot(String code, String title) {
        return new TaxReturnSlot(code, title, 0, 0.0, "", "", TaxReturnSlotStatus.CREATED);
    }
}
