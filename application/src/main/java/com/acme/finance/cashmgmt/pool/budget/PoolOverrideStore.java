package com.acme.finance.cashmgmt.pool.budget;

import java.util.List;
import java.util.Optional;

/** Keeps pool overrides by code. */
public interface PoolOverrideStore {
    Optional<PoolOverride> find(String code);

    void save(PoolOverride item);

    boolean remove(String code);

    List<PoolOverride> list();
}
