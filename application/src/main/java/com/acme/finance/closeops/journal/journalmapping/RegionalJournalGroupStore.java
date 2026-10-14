package com.acme.finance.closeops.journal.journalmapping;

import java.util.List;
import java.util.Optional;

/** Keeps regional journal groups by code. */
public interface RegionalJournalGroupStore {
    Optional<RegionalJournalGroup> find(String code);

    void save(RegionalJournalGroup item);

    boolean remove(String code);

    List<RegionalJournalGroup> list();
}
