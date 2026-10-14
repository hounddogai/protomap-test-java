package com.acme.finance.investor.nav.budget;

public final class NavSlots {
    private NavSlots() {}

    /** Starts a nav slot in status requested. */
    public static NavSlot newNavSlot(String code, String title) {
        return new NavSlot(code, title, 0, 0.0, "", "", 0.0, NavSlotStatus.REQUESTED);
    }
}
