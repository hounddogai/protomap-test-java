package com.acme.finance.fpna.driver.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps driver allocations by code. */
public interface DriverAllocationStore {
    Optional<DriverAllocation> find(String code);

    void save(DriverAllocation item);

    boolean remove(String code);

    List<DriverAllocation> list();
}
