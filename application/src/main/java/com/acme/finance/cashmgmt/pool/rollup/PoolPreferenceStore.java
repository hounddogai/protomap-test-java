package com.acme.finance.cashmgmt.pool.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps pool preferences by code. */
public interface PoolPreferenceStore {
    Optional<PoolPreference> find(String code);

    void save(PoolPreference item);

    boolean remove(String code);

    List<PoolPreference> list();
}
