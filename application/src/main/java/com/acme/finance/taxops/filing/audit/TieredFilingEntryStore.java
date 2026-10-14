package com.acme.finance.taxops.filing.audit;

import java.util.List;
import java.util.Optional;

/** Keeps tiered filing entries by code. */
public interface TieredFilingEntryStore {
    Optional<TieredFilingEntry> find(String code);

    void save(TieredFilingEntry item);

    boolean remove(String code);

    List<TieredFilingEntry> list();
}
