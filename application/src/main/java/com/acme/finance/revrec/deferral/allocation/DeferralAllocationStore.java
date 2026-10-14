package com.acme.finance.revrec.deferral.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps deferral allocations by code. */
public interface DeferralAllocationStore {
    Optional<DeferralAllocation> find(String code);

    void save(DeferralAllocation item);

    boolean remove(String code);

    List<DeferralAllocation> list();
}
