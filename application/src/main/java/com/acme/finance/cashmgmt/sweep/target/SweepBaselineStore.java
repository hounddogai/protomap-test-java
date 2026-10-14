package com.acme.finance.cashmgmt.sweep.target;

import java.util.List;
import java.util.Optional;

/** Keeps sweep baselines by code. */
public interface SweepBaselineStore {
    Optional<SweepBaseline> find(String code);

    void save(SweepBaseline item);

    boolean remove(String code);

    List<SweepBaseline> list();
}
