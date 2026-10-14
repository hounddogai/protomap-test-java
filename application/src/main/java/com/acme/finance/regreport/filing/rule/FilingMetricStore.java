package com.acme.finance.regreport.filing.rule;

import java.util.List;
import java.util.Optional;

/** Keeps filing metrics by code. */
public interface FilingMetricStore {
    Optional<FilingMetric> find(String code);

    void save(FilingMetric item);

    boolean remove(String code);

    List<FilingMetric> list();
}
