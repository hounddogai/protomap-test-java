package com.acme.finance.credit.exposure.audit;

import java.util.List;
import java.util.Optional;

/** Keeps legacy exposure thresholds by code. */
public interface LegacyExposureThresholdStore {
    Optional<LegacyExposureThreshold> find(String code);

    void save(LegacyExposureThreshold item);

    boolean remove(String code);

    List<LegacyExposureThreshold> list();
}
