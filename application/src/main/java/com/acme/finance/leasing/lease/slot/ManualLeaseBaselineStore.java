package com.acme.finance.leasing.lease.slot;

import java.util.List;
import java.util.Optional;

/** Keeps manual lease baselines by code. */
public interface ManualLeaseBaselineStore {
    Optional<ManualLeaseBaseline> find(String code);

    void save(ManualLeaseBaseline item);

    boolean remove(String code);

    List<ManualLeaseBaseline> list();
}
