package com.acme.finance.fpna.allocation.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled allocation profiles by code. */
public interface ScheduledAllocationProfileStore {
    Optional<ScheduledAllocationProfile> find(String code);

    void save(ScheduledAllocationProfile item);

    boolean remove(String code);

    List<ScheduledAllocationProfile> list();
}
