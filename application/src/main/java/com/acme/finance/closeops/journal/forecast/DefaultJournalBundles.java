package com.acme.finance.closeops.journal.forecast;

import java.util.ArrayList;

public final class DefaultJournalBundles {
    private DefaultJournalBundles() {}

    /** Starts a default journal bundle in status open. */
    public static DefaultJournalBundle newDefaultJournalBundle(String code, String title) {
        return new DefaultJournalBundle(
                code,
                title,
                0.0,
                false,
                0.0,
                0.0,
                new ArrayList<>(),
                "",
                "",
                DefaultJournalBundleStatus.OPEN);
    }
}
