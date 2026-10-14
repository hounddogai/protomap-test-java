package com.acme.finance.leasing.lease.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps tiered lease estimates by code. */
public interface TieredLeaseEstimateStore {
    Optional<TieredLeaseEstimate> find(String code);

    void save(TieredLeaseEstimate item);

    boolean remove(String code);

    List<TieredLeaseEstimate> list();
}
