package com.acme.finance.leasing.renewal.summary;

import java.util.List;
import java.util.Optional;

/** Keeps renewal allocations by code. */
public interface RenewalAllocationStore {
    Optional<RenewalAllocation> find(String code);

    void save(RenewalAllocation item);

    boolean remove(String code);

    List<RenewalAllocation> list();
}
