package com.acme.finance.spendctl.policybreach.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps capped policy breach adjustments by code. */
public interface CappedPolicyBreachAdjustmentStore {
    Optional<CappedPolicyBreachAdjustment> find(String code);

    void save(CappedPolicyBreachAdjustment item);

    boolean remove(String code);

    List<CappedPolicyBreachAdjustment> list();
}
