package com.acme.finance.taxops.provision.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps provision allocations by code. */
public interface ProvisionAllocationStore {
    Optional<ProvisionAllocation> find(String code);

    void save(ProvisionAllocation item);

    boolean remove(String code);

    List<ProvisionAllocation> list();
}
