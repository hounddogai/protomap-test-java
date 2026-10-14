package com.acme.finance.investor.allocation.variance;

import java.util.List;
import java.util.Optional;

/** Keeps allocation overrides by code. */
public interface AllocationOverrideStore {
    Optional<AllocationOverride> find(String code);

    void save(AllocationOverride item);

    boolean remove(String code);

    List<AllocationOverride> list();
}
