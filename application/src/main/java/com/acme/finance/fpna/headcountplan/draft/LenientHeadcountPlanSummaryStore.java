package com.acme.finance.fpna.headcountplan.draft;

import java.util.List;
import java.util.Optional;

/** Keeps lenient headcount plan summaries by code. */
public interface LenientHeadcountPlanSummaryStore {
    Optional<LenientHeadcountPlanSummary> find(String code);

    void save(LenientHeadcountPlanSummary item);

    boolean remove(String code);

    List<LenientHeadcountPlanSummary> list();
}
