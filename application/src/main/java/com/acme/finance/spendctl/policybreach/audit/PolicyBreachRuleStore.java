package com.acme.finance.spendctl.policybreach.audit;

import java.util.List;
import java.util.Optional;

/** Keeps policy breach rules by code. */
public interface PolicyBreachRuleStore {
    Optional<PolicyBreachRule> find(String code);

    void save(PolicyBreachRule item);

    boolean remove(String code);

    List<PolicyBreachRule> list();
}
