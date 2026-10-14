package com.acme.finance.fpna.planversion.slot;

import java.util.List;
import java.util.Optional;

/** Keeps batched plan version slots by code. */
public interface BatchedPlanVersionSlotStore {
    Optional<BatchedPlanVersionSlot> find(String code);

    void save(BatchedPlanVersionSlot item);

    boolean remove(String code);

    List<BatchedPlanVersionSlot> list();
}
