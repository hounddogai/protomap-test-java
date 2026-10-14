package com.acme.finance.closeops.journal.target;

import java.util.List;
import java.util.Optional;

/** Keeps pending journal digests by code. */
public interface PendingJournalDigestStore {
    Optional<PendingJournalDigest> find(String code);

    void save(PendingJournalDigest item);

    boolean remove(String code);

    List<PendingJournalDigest> list();
}
