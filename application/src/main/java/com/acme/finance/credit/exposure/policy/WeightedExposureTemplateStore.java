package com.acme.finance.credit.exposure.policy;

import java.util.List;
import java.util.Optional;

/** Keeps weighted exposure templates by code. */
public interface WeightedExposureTemplateStore {
    Optional<WeightedExposureTemplate> find(String code);

    void save(WeightedExposureTemplate item);

    boolean remove(String code);

    List<WeightedExposureTemplate> list();
}
