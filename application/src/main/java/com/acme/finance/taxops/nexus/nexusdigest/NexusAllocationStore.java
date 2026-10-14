package com.acme.finance.taxops.nexus.nexusdigest;

import java.util.List;
import java.util.Optional;

/** Keeps nexus allocations by code. */
public interface NexusAllocationStore {
    Optional<NexusAllocation> find(String code);

    void save(NexusAllocation item);

    boolean remove(String code);

    List<NexusAllocation> list();
}
