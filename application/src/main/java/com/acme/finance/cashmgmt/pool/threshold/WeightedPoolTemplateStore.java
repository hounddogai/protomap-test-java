package com.acme.finance.cashmgmt.pool.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps weighted pool templates by code. */
public interface WeightedPoolTemplateStore {
    Optional<WeightedPoolTemplate> find(String code);

    void save(WeightedPoolTemplate item);

    boolean remove(String code);

    List<WeightedPoolTemplate> list();
}
