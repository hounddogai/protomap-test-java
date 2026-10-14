package com.acme.finance.taxops.filing.entry;

import java.util.List;
import java.util.Optional;

/** Keeps filing entries by code. */
public interface FilingEntryStore {
    Optional<FilingEntry> find(String code);

    void save(FilingEntry item);

    boolean remove(String code);

    List<FilingEntry> list();
}
