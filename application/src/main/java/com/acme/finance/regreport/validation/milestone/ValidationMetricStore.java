package com.acme.finance.regreport.validation.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps validation metrics by code. */
public interface ValidationMetricStore {
    Optional<ValidationMetric> find(String code);

    void save(ValidationMetric item);

    boolean remove(String code);

    List<ValidationMetric> list();
}
