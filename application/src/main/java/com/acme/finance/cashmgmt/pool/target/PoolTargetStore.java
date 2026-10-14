package com.acme.finance.cashmgmt.pool.target;

import java.util.List;
import java.util.Optional;

/** Keeps pool targets by code. */
public interface PoolTargetStore {
    Optional<PoolTarget> find(String code);

    void save(PoolTarget item);

    boolean remove(String code);

    List<PoolTarget> list();
}
