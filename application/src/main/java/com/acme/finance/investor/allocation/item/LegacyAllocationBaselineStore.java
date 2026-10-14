package com.acme.finance.investor.allocation.item;

import java.util.List;
import java.util.Optional;

/** Keeps legacy allocation baselines by code. */
public interface LegacyAllocationBaselineStore {
    Optional<LegacyAllocationBaseline> find(String code);

    void save(LegacyAllocationBaseline item);

    boolean remove(String code);

    List<LegacyAllocationBaseline> list();
}
