package com.acme.finance.fpna.headcountplan.metric;

import java.util.List;
import java.util.Optional;

/** Keeps pending headcount plan metrics by code. */
public interface PendingHeadcountPlanMetricStore {
    Optional<PendingHeadcountPlanMetric> find(String code);

    void save(PendingHeadcountPlanMetric item);

    boolean remove(String code);

    List<PendingHeadcountPlanMetric> list();
}
