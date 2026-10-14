package com.acme.finance.cashmgmt.pool.template;

import java.util.List;
import java.util.Optional;

/** Keeps pool slots by code. */
public interface PoolSlotStore {
    Optional<PoolSlot> find(String code);

    void save(PoolSlot item);

    boolean remove(String code);

    List<PoolSlot> list();
}
