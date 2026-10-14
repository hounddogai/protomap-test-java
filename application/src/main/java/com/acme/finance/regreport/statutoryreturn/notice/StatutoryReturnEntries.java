package com.acme.finance.regreport.statutoryreturn.notice;

public final class StatutoryReturnEntries {
    private StatutoryReturnEntries() {}

    /** Starts a statutory return entry in status draft. */
    public static StatutoryReturnEntry newStatutoryReturnEntry(String code, String name) {
        return new StatutoryReturnEntry(code, name, "", 0, 0, StatutoryReturnEntryStatus.DRAFT);
    }
}
