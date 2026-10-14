package com.acme.finance.credit.exposure.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps tiered exposure allocations by code. */
public interface TieredExposureAllocationStore {
    Optional<TieredExposureAllocation> find(String code);

    void save(TieredExposureAllocation item);

    boolean remove(String code);

    List<TieredExposureAllocation> list();
}
