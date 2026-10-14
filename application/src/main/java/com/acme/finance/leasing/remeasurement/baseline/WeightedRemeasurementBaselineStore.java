package com.acme.finance.leasing.remeasurement.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps weighted remeasurement baselines by code. */
public interface WeightedRemeasurementBaselineStore {
    Optional<WeightedRemeasurementBaseline> find(String code);

    void save(WeightedRemeasurementBaseline item);

    boolean remove(String code);

    List<WeightedRemeasurementBaseline> list();
}
