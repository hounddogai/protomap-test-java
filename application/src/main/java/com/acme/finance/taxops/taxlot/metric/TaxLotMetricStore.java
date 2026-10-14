package com.acme.finance.taxops.taxlot.metric;

import java.util.List;
import java.util.Optional;

/** Keeps tax lot metrics by code. */
public interface TaxLotMetricStore {
    Optional<TaxLotMetric> find(String code);

    void save(TaxLotMetric item);

    boolean remove(String code);

    List<TaxLotMetric> list();
}
