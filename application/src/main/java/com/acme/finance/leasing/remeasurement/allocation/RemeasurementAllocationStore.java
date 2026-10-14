package com.acme.finance.leasing.remeasurement.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps remeasurement allocations by code. */
public interface RemeasurementAllocationStore {
    Optional<RemeasurementAllocation> find(String code);

    void save(RemeasurementAllocation item);

    boolean remove(String code);

    List<RemeasurementAllocation> list();
}
