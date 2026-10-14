package com.acme.finance.investor.allocation.allocationvariance;

import java.util.List;
import java.util.Optional;

/** Keeps strict allocation cycles by code. */
public interface StrictAllocationCycleStore {
    Optional<StrictAllocationCycle> find(String code);

    void save(StrictAllocationCycle item);

    boolean remove(String code);

    List<StrictAllocationCycle> list();
}
