package com.acme.finance.fpna.allocation.profile;

import java.util.List;
import java.util.Optional;

/** Keeps allocation rollups by code. */
public interface AllocationRollupStore {
    Optional<AllocationRollup> find(String code);

    void save(AllocationRollup item);

    boolean remove(String code);

    List<AllocationRollup> list();
}
