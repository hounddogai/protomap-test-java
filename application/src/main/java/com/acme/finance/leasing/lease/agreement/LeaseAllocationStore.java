package com.acme.finance.leasing.lease.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps lease allocations by code. */
public interface LeaseAllocationStore {
    Optional<LeaseAllocation> find(String code);

    void save(LeaseAllocation item);

    boolean remove(String code);

    List<LeaseAllocation> list();
}
