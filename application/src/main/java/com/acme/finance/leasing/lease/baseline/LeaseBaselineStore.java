package com.acme.finance.leasing.lease.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps lease baselines by code. */
public interface LeaseBaselineStore {
    Optional<LeaseBaseline> find(String code);

    void save(LeaseBaseline item);

    boolean remove(String code);

    List<LeaseBaseline> list();
}
