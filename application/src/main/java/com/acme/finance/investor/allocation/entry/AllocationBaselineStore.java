package com.acme.finance.investor.allocation.entry;

import java.util.List;
import java.util.Optional;

/** Keeps allocation baselines by code. */
public interface AllocationBaselineStore {
    Optional<AllocationBaseline> find(String code);

    void save(AllocationBaseline item);

    boolean remove(String code);

    List<AllocationBaseline> list();
}
