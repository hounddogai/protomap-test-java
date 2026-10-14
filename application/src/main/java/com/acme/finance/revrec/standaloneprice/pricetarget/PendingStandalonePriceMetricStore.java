package com.acme.finance.revrec.standaloneprice.pricetarget;

import java.util.List;
import java.util.Optional;

/** Keeps pending standalone price metrics by code. */
public interface PendingStandalonePriceMetricStore {
    Optional<PendingStandalonePriceMetric> find(String code);

    void save(PendingStandalonePriceMetric item);

    boolean remove(String code);

    List<PendingStandalonePriceMetric> list();
}
