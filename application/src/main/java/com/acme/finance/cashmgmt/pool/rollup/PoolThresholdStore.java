package com.acme.finance.cashmgmt.pool.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps pool thresholds by code. */
public interface PoolThresholdStore {
    Optional<PoolThreshold> find(String code);

    void save(PoolThreshold item);

    boolean remove(String code);

    List<PoolThreshold> list();
}
