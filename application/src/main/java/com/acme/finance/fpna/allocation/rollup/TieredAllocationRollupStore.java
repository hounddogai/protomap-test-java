package com.acme.finance.fpna.allocation.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps tiered allocation rollups by code. */
public interface TieredAllocationRollupStore {
    Optional<TieredAllocationRollup> find(String code);

    void save(TieredAllocationRollup item);

    boolean remove(String code);

    List<TieredAllocationRollup> list();
}
