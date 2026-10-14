package com.acme.finance.leasing.remeasurement.score;

import java.util.List;
import java.util.Optional;

/** Keeps remeasurement scores by code. */
public interface RemeasurementScoreStore {
    Optional<RemeasurementScore> find(String code);

    void save(RemeasurementScore item);

    boolean remove(String code);

    List<RemeasurementScore> list();
}
