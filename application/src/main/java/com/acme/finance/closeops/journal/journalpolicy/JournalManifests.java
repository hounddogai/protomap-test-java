package com.acme.finance.closeops.journal.journalpolicy;

public final class JournalManifests {
    private JournalManifests() {}

    /** Starts a journal manifest in status open. */
    public static JournalManifest newJournalManifest(String code, String name) {
        return new JournalManifest(code, name, 0, false, 0, 0, JournalManifestStatus.OPEN);
    }
}
