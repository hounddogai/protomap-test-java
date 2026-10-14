package com.acme.finance.leasing.lease.plan;

import java.util.List;
import java.util.Optional;

/** Keeps lease estimates by code. */
public interface LeaseEstimateStore {
    Optional<LeaseEstimate> find(String code);

    void save(LeaseEstimate item);

    boolean remove(String code);

    List<LeaseEstimate> list();
}
