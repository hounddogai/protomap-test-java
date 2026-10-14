package com.acme.finance.fpna.allocation.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps manual allocation overrides by code. */
public interface ManualAllocationOverrideStore {
    Optional<ManualAllocationOverride> find(String code);

    void save(ManualAllocationOverride item);

    boolean remove(String code);

    List<ManualAllocationOverride> list();
}
