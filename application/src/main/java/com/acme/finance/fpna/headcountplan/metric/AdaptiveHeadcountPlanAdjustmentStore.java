package com.acme.finance.fpna.headcountplan.metric;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive headcount plan adjustments by code. */
public interface AdaptiveHeadcountPlanAdjustmentStore {
    Optional<AdaptiveHeadcountPlanAdjustment> find(String code);

    void save(AdaptiveHeadcountPlanAdjustment item);

    boolean remove(String code);

    List<AdaptiveHeadcountPlanAdjustment> list();
}
