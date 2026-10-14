package com.acme.finance.revrec.billing.rule;

import java.util.List;
import java.util.Optional;

/** Keeps billing rollups by code. */
public interface BillingRollupStore {
    Optional<BillingRollup> find(String code);

    void save(BillingRollup item);

    boolean remove(String code);

    List<BillingRollup> list();
}
