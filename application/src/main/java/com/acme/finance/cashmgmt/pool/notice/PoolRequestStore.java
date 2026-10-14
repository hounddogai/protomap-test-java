package com.acme.finance.cashmgmt.pool.notice;

import java.util.List;
import java.util.Optional;

/** Keeps pool requests by code. */
public interface PoolRequestStore {
    Optional<PoolRequest> find(String code);

    void save(PoolRequest item);

    boolean remove(String code);

    List<PoolRequest> list();
}
