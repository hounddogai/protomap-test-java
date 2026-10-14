package com.acme.finance.fpna.allocation.allocationoverride;

import java.util.List;
import java.util.Optional;

/** Keeps tiered allocation overrides by code. */
public interface TieredAllocationOverrideStore {
    Optional<TieredAllocationOverride> find(String code);

    void save(TieredAllocationOverride item);

    boolean remove(String code);

    List<TieredAllocationOverride> list();
}
