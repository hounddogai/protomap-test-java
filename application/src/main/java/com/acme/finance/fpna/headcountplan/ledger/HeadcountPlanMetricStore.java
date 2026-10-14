package com.acme.finance.fpna.headcountplan.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps headcount plan metrics by code. */
public interface HeadcountPlanMetricStore {
    Optional<HeadcountPlanMetric> find(String code);

    void save(HeadcountPlanMetric item);

    boolean remove(String code);

    List<HeadcountPlanMetric> list();
}
