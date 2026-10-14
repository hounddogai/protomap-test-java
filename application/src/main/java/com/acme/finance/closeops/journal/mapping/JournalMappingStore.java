package com.acme.finance.closeops.journal.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps journal mappings by code. */
public interface JournalMappingStore {
    Optional<JournalMapping> find(String code);

    void save(JournalMapping item);

    boolean remove(String code);

    List<JournalMapping> list();
}
