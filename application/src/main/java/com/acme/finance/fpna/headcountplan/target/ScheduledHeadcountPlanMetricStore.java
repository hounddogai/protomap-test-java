package com.acme.finance.fpna.headcountplan.target;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled headcount plan metrics by code. */
public interface ScheduledHeadcountPlanMetricStore {
    Optional<ScheduledHeadcountPlanMetric> find(String code);

    void save(ScheduledHeadcountPlanMetric item);

    boolean remove(String code);

    List<ScheduledHeadcountPlanMetric> list();
}
