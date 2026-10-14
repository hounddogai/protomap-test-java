package com.acme.finance.closeops.journal.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps capped journal allocations by code. */
public interface CappedJournalAllocationStore {
    Optional<CappedJournalAllocation> find(String code);

    void save(CappedJournalAllocation item);

    boolean remove(String code);

    List<CappedJournalAllocation> list();
}
