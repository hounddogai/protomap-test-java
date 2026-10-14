package com.acme.finance.investor.capitalcall.template;

public final class CapitalCallSlots {
    private CapitalCallSlots() {}

    /** Starts a capital call slot in status planned. */
    public static CapitalCallSlot newCapitalCallSlot(String code, String title) {
        return new CapitalCallSlot(code, title, false, "", "", 0.0, CapitalCallSlotStatus.PLANNED);
    }
}
