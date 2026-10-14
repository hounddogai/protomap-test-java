package com.acme.finance.investor.allocation.entry;

import java.util.List;
import java.util.Optional;

/** Keeps allocation entries by code. */
public interface AllocationEntryStore {
    Optional<AllocationEntry> find(String code);

    void save(AllocationEntry item);

    boolean remove(String code);

    List<AllocationEntry> list();
}
