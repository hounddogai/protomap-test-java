package com.acme.finance.cashmgmt.sweep.slot;

import java.util.List;
import java.util.Optional;

/** Keeps sweep variances by code. */
public interface SweepVarianceStore {
    Optional<SweepVariance> find(String code);

    void save(SweepVariance item);

    boolean remove(String code);

    List<SweepVariance> list();
}
