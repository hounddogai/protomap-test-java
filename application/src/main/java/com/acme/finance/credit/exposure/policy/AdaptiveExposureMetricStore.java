package com.acme.finance.credit.exposure.policy;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive exposure metrics by code. */
public interface AdaptiveExposureMetricStore {
    Optional<AdaptiveExposureMetric> find(String code);

    void save(AdaptiveExposureMetric item);

    boolean remove(String code);

    List<AdaptiveExposureMetric> list();
}
