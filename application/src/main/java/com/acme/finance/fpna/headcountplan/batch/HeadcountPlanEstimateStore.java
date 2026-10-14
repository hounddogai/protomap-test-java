package com.acme.finance.fpna.headcountplan.batch;

import java.util.List;
import java.util.Optional;

/** Keeps headcount plan estimates by code. */
public interface HeadcountPlanEstimateStore {
    Optional<HeadcountPlanEstimate> find(String code);

    void save(HeadcountPlanEstimate item);

    boolean remove(String code);

    List<HeadcountPlanEstimate> list();
}
