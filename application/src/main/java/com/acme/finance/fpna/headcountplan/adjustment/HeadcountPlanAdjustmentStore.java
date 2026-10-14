package com.acme.finance.fpna.headcountplan.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps headcount plan adjustments by code. */
public interface HeadcountPlanAdjustmentStore {
    Optional<HeadcountPlanAdjustment> find(String code);

    void save(HeadcountPlanAdjustment item);

    boolean remove(String code);

    List<HeadcountPlanAdjustment> list();
}
