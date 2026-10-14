package com.acme.finance.closeops.journal.journalmapping;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive journal mappings by code. */
public interface AdaptiveJournalMappingStore {
    Optional<AdaptiveJournalMapping> find(String code);

    void save(AdaptiveJournalMapping item);

    boolean remove(String code);

    List<AdaptiveJournalMapping> list();
}
