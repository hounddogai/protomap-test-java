package com.acme.finance.revrec.standaloneprice.metric;

import java.util.List;
import java.util.Optional;

/** Keeps standalone price metrics by code. */
public interface StandalonePriceMetricStore {
    Optional<StandalonePriceMetric> find(String code);

    void save(StandalonePriceMetric item);

    boolean remove(String code);

    List<StandalonePriceMetric> list();
}
