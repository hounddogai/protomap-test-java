package com.acme.finance.fpna.headcountplan.claim;

import java.util.List;
import java.util.Optional;

/** Keeps primary headcount plan estimates by code. */
public interface PrimaryHeadcountPlanEstimateStore {
    Optional<PrimaryHeadcountPlanEstimate> find(String code);

    void save(PrimaryHeadcountPlanEstimate item);

    boolean remove(String code);

    List<PrimaryHeadcountPlanEstimate> list();
}
