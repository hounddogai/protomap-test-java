package com.acme.finance.cashmgmt.pool.target;

import java.util.List;
import java.util.Optional;

/** Keeps pool baselines by code. */
public interface PoolBaselineStore {
    Optional<PoolBaseline> find(String code);

    void save(PoolBaseline item);

    boolean remove(String code);

    List<PoolBaseline> list();
}
