package com.acme.finance.leasing.lease.leaserollup;

import java.util.List;
import java.util.Optional;

/** Keeps tiered lease rollups by code. */
public interface TieredLeaseRollupStore {
    Optional<TieredLeaseRollup> find(String code);

    void save(TieredLeaseRollup item);

    boolean remove(String code);

    List<TieredLeaseRollup> list();
}
