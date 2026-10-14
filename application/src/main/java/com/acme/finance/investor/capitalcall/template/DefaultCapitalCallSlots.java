package com.acme.finance.investor.capitalcall.template;

public final class DefaultCapitalCallSlots {
    private DefaultCapitalCallSlots() {}

    /** Starts a default capital call slot in status draft. */
    public static DefaultCapitalCallSlot newDefaultCapitalCallSlot(String code, String title) {
        return new DefaultCapitalCallSlot(code, title, "", 0, "", 0, DefaultCapitalCallSlotStatus.DRAFT);
    }
}
