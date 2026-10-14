package com.acme.finance.taxops.filing.filingentry;

import java.util.List;
import java.util.Optional;

/** Keeps weighted filing entries by code. */
public interface WeightedFilingEntryStore {
    Optional<WeightedFilingEntry> find(String code);

    void save(WeightedFilingEntry item);

    boolean remove(String code);

    List<WeightedFilingEntry> list();
}
