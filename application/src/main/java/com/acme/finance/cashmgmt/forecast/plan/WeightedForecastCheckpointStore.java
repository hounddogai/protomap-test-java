package com.acme.finance.cashmgmt.forecast.plan;

import java.util.List;
import java.util.Optional;

/** Keeps weighted forecast checkpoints by code. */
public interface WeightedForecastCheckpointStore {
    Optional<WeightedForecastCheckpoint> find(String code);

    void save(WeightedForecastCheckpoint item);

    boolean remove(String code);

    List<WeightedForecastCheckpoint> list();
}
