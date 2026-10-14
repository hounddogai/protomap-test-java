package com.acme.finance.credit.limitbreach.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps limit breach adjustments by code. */
public interface LimitBreachAdjustmentStore {
    Optional<LimitBreachAdjustment> find(String code);

    void save(LimitBreachAdjustment item);

    boolean remove(String code);

    List<LimitBreachAdjustment> list();
}
