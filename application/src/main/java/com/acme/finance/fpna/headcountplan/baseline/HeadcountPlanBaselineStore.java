package com.acme.finance.fpna.headcountplan.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps headcount plan baselines by code. */
public interface HeadcountPlanBaselineStore {
    Optional<HeadcountPlanBaseline> find(String code);

    void save(HeadcountPlanBaseline item);

    boolean remove(String code);

    List<HeadcountPlanBaseline> list();
}
