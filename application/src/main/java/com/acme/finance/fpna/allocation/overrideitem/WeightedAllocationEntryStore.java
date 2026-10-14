package com.acme.finance.fpna.allocation.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps weighted allocation entries by code. */
public interface WeightedAllocationEntryStore {
    Optional<WeightedAllocationEntry> find(String code);

    void save(WeightedAllocationEntry item);

    boolean remove(String code);

    List<WeightedAllocationEntry> list();
}
