package com.acme.finance.taxops.withholding.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps withholding metrics by code. */
public interface WithholdingMetricStore {
    Optional<WithholdingMetric> find(String code);

    void save(WithholdingMetric item);

    boolean remove(String code);

    List<WithholdingMetric> list();
}
