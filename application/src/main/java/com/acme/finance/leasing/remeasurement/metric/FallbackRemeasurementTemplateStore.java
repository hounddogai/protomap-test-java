package com.acme.finance.leasing.remeasurement.metric;

import java.util.List;
import java.util.Optional;

/** Keeps fallback remeasurement templates by code. */
public interface FallbackRemeasurementTemplateStore {
    Optional<FallbackRemeasurementTemplate> find(String code);

    void save(FallbackRemeasurementTemplate item);

    boolean remove(String code);

    List<FallbackRemeasurementTemplate> list();
}
