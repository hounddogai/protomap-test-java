package com.acme.finance.cashmgmt.pool.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps pool estimates by code. */
public interface PoolEstimateStore {
    Optional<PoolEstimate> find(String code);

    void save(PoolEstimate item);

    boolean remove(String code);

    List<PoolEstimate> list();
}
