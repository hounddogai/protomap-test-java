package com.acme.finance.closeops.journal.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps global journal allocations by code. */
public interface GlobalJournalAllocationStore {
    Optional<GlobalJournalAllocation> find(String code);

    void save(GlobalJournalAllocation item);

    boolean remove(String code);

    List<GlobalJournalAllocation> list();
}
