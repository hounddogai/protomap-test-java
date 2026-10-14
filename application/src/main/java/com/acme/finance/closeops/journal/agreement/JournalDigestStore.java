package com.acme.finance.closeops.journal.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps journal digests by code. */
public interface JournalDigestStore {
    Optional<JournalDigest> find(String code);

    void save(JournalDigest item);

    boolean remove(String code);

    List<JournalDigest> list();
}
