package com.acme.finance.revrec.billing.rule;

import java.util.List;
import java.util.Optional;

/** Keeps billing rules by code. */
public interface BillingRuleStore {
    Optional<BillingRule> find(String code);

    void save(BillingRule item);

    boolean remove(String code);

    List<BillingRule> list();
}
