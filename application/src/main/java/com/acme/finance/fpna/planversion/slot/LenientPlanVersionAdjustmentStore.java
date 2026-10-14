package com.acme.finance.fpna.planversion.slot;

import java.util.List;
import java.util.Optional;

/** Keeps lenient plan version adjustments by code. */
public interface LenientPlanVersionAdjustmentStore {
    Optional<LenientPlanVersionAdjustment> find(String code);

    void save(LenientPlanVersionAdjustment item);

    boolean remove(String code);

    List<LenientPlanVersionAdjustment> list();
}
