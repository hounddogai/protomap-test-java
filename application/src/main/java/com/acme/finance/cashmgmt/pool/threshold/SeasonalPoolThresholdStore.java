package com.acme.finance.cashmgmt.pool.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal pool thresholds by code. */
public interface SeasonalPoolThresholdStore {
    Optional<SeasonalPoolThreshold> find(String code);

    void save(SeasonalPoolThreshold item);

    boolean remove(String code);

    List<SeasonalPoolThreshold> list();
}
