package com.acme.finance.fpna.planversion.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps plan version slots by code. */
public interface PlanVersionSlotStore {
    Optional<PlanVersionSlot> find(String code);

    void save(PlanVersionSlot item);

    boolean remove(String code);

    List<PlanVersionSlot> list();
}
