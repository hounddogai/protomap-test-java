package com.acme.finance.taxops.filing.filingforecast;

import java.util.List;
import java.util.Optional;

/** Keeps strict filing entries by code. */
public interface StrictFilingEntryStore {
    Optional<StrictFilingEntry> find(String code);

    void save(StrictFilingEntry item);

    boolean remove(String code);

    List<StrictFilingEntry> list();
}
