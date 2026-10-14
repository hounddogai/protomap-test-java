package com.acme.finance.cashmgmt.sweep.score;

import java.util.List;
import java.util.Optional;

/** Keeps weighted sweep variances by code. */
public interface WeightedSweepVarianceStore {
    Optional<WeightedSweepVariance> find(String code);

    void save(WeightedSweepVariance item);

    boolean remove(String code);

    List<WeightedSweepVariance> list();
}
