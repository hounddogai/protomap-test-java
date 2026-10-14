package com.acme.finance.credit.exposure.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps exposure thresholds by code. */
public interface ExposureThresholdStore {
    Optional<ExposureThreshold> find(String code);

    void save(ExposureThreshold item);

    boolean remove(String code);

    List<ExposureThreshold> list();
}
