package com.acme.finance.closeops.journal.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps journal requests by code. */
public interface JournalRequestStore {
    Optional<JournalRequest> find(String code);

    void save(JournalRequest item);

    boolean remove(String code);

    List<JournalRequest> list();
}
