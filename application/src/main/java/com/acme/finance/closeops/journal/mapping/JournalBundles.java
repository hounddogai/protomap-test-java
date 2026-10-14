package com.acme.finance.closeops.journal.mapping;

public final class JournalBundles {
    private JournalBundles() {}

    /** Starts a journal bundle in status proposed. */
    public static JournalBundle newJournalBundle(String code, String name) {
        return new JournalBundle(code, name, "", 0, "", 0, 0.0, "", 0.0, 0.0, JournalBundleStatus.PROPOSED);
    }
}
