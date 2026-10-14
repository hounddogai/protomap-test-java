package com.acme.finance.investor.nav.overrideitem;

public final class NavEntries {
    private NavEntries() {}

    /** Starts a nav entry in status open. */
    public static NavEntry newNavEntry(String code, String title) {
        return new NavEntry(code, title, "", 0.0, 0, NavEntryStatus.OPEN);
    }
}
