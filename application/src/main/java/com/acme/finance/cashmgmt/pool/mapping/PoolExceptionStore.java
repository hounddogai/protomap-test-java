package com.acme.finance.cashmgmt.pool.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps pool exceptions by code. */
public interface PoolExceptionStore {
    Optional<PoolException> find(String code);

    void save(PoolException item);

    boolean remove(String code);

    List<PoolException> list();
}
