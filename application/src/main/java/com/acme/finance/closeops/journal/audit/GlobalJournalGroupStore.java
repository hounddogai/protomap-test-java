package com.acme.finance.closeops.journal.audit;

import java.util.List;
import java.util.Optional;

/** Keeps global journal groups by code. */
public interface GlobalJournalGroupStore {
    Optional<GlobalJournalGroup> find(String code);

    void save(GlobalJournalGroup item);

    boolean remove(String code);

    List<GlobalJournalGroup> list();
}
