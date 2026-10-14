package com.acme.finance.credit.limitbreach.breachagreement;

import java.util.List;
import java.util.Optional;

/** Keeps batched limit breach adjustments by code. */
public interface BatchedLimitBreachAdjustmentStore {
    Optional<BatchedLimitBreachAdjustment> find(String code);

    void save(BatchedLimitBreachAdjustment item);

    boolean remove(String code);

    List<BatchedLimitBreachAdjustment> list();
}
