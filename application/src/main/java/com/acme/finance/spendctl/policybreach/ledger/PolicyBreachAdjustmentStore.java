package com.acme.finance.spendctl.policybreach.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps policy breach adjustments by code. */
public interface PolicyBreachAdjustmentStore {
    Optional<PolicyBreachAdjustment> find(String code);

    void save(PolicyBreachAdjustment item);

    boolean remove(String code);

    List<PolicyBreachAdjustment> list();
}
