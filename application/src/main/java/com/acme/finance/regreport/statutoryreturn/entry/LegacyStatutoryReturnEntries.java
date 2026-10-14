package com.acme.finance.regreport.statutoryreturn.entry;

public final class LegacyStatutoryReturnEntries {
    private LegacyStatutoryReturnEntries() {}

    /** Starts a legacy statutory return entry in status draft. */
    public static LegacyStatutoryReturnEntry newLegacyStatutoryReturnEntry(String code, String title) {
        return new LegacyStatutoryReturnEntry(
                code,
                title,
                0,
                "",
                0.0,
                "",
                "",
                "",
                LegacyStatutoryReturnEntryStatus.DRAFT);
    }
}
