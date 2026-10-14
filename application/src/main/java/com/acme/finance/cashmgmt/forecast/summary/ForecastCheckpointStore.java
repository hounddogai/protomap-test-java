package com.acme.finance.cashmgmt.forecast.summary;

import java.util.List;
import java.util.Optional;

/** Keeps forecast checkpoints by code. */
public interface ForecastCheckpointStore {
    Optional<ForecastCheckpoint> find(String code);

    void save(ForecastCheckpoint item);

    boolean remove(String code);

    List<ForecastCheckpoint> list();
}
