package com.acme.finance.credit.exposure.claim;

import java.util.List;
import java.util.Optional;

/** Keeps exposure metrics by code. */
public interface ExposureMetricStore {
    Optional<ExposureMetric> find(String code);

    void save(ExposureMetric item);

    boolean remove(String code);

    List<ExposureMetric> list();
}
