package com.acme.finance.fpna.headcountplan.tier;

import java.util.List;
import java.util.Optional;

/** Keeps headcount plan summaries by code. */
public interface HeadcountPlanSummaryStore {
    Optional<HeadcountPlanSummary> find(String code);

    void save(HeadcountPlanSummary item);

    boolean remove(String code);

    List<HeadcountPlanSummary> list();
}
