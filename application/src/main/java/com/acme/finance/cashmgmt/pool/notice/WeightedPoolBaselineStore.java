package com.acme.finance.cashmgmt.pool.notice;

import java.util.List;
import java.util.Optional;

/** Keeps weighted pool baselines by code. */
public interface WeightedPoolBaselineStore {
    Optional<WeightedPoolBaseline> find(String code);

    void save(WeightedPoolBaseline item);

    boolean remove(String code);

    List<WeightedPoolBaseline> list();
}
