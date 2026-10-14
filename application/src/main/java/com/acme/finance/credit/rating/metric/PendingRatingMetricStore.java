package com.acme.finance.credit.rating.metric;

import java.util.List;
import java.util.Optional;

/** Keeps pending rating metrics by code. */
public interface PendingRatingMetricStore {
    Optional<PendingRatingMetric> find(String code);

    void save(PendingRatingMetric item);

    boolean remove(String code);

    List<PendingRatingMetric> list();
}
