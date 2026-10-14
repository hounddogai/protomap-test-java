package com.acme.finance.fpna.planversion.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps plan version adjustments by code. */
public interface PlanVersionAdjustmentStore {
    Optional<PlanVersionAdjustment> find(String code);

    void save(PlanVersionAdjustment item);

    boolean remove(String code);

    List<PlanVersionAdjustment> list();
}
