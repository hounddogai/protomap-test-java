package com.acme.finance.fpna.allocation.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled allocation exceptions by code. */
public interface ScheduledAllocationExceptionStore {
    Optional<ScheduledAllocationException> find(String code);

    void save(ScheduledAllocationException item);

    boolean remove(String code);

    List<ScheduledAllocationException> list();
}
