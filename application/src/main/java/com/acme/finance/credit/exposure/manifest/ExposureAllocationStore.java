package com.acme.finance.credit.exposure.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps exposure allocations by code. */
public interface ExposureAllocationStore {
    Optional<ExposureAllocation> find(String code);

    void save(ExposureAllocation item);

    boolean remove(String code);

    List<ExposureAllocation> list();
}
