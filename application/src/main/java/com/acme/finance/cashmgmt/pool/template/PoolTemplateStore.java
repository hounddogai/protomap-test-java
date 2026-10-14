package com.acme.finance.cashmgmt.pool.template;

import java.util.List;
import java.util.Optional;

/** Keeps pool templates by code. */
public interface PoolTemplateStore {
    Optional<PoolTemplate> find(String code);

    void save(PoolTemplate item);

    boolean remove(String code);

    List<PoolTemplate> list();
}
