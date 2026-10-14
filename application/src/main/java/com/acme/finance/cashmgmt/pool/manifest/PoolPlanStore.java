package com.acme.finance.cashmgmt.pool.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps pool plans by code. */
public interface PoolPlanStore {
    Optional<PoolPlan> find(String code);

    void save(PoolPlan item);

    boolean remove(String code);

    List<PoolPlan> list();
}
