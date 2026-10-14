package com.acme.finance.cashmgmt.forecast.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps forecast digests by code. */
public interface ForecastDigestStore {
    Optional<ForecastDigest> find(String code);

    void save(ForecastDigest item);

    boolean remove(String code);

    List<ForecastDigest> list();
}
