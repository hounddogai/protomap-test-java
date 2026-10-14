package com.acme.finance.cashmgmt.sweep.notice;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal sweep thresholds by code. */
public interface SeasonalSweepThresholdStore {
    Optional<SeasonalSweepThreshold> find(String code);

    void save(SeasonalSweepThreshold item);

    boolean remove(String code);

    List<SeasonalSweepThreshold> list();
}
