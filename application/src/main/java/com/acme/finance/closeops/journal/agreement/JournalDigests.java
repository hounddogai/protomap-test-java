package com.acme.finance.closeops.journal.agreement;

import java.util.HashMap;

public final class JournalDigests {
    private JournalDigests() {}

    /** Starts a journal digest in status created. */
    public static JournalDigest newJournalDigest(String code, String name) {
        return new JournalDigest(code, name, 0.0, "", false, "", new HashMap<>(), "", "", JournalDigestStatus.CREATED);
    }
}
