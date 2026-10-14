package com.acme.finance.spendctl.policybreach.breachwindow;

import java.util.List;
import java.util.Optional;

/** Keeps manual policy breach rules by code. */
public interface ManualPolicyBreachRuleStore {
    Optional<ManualPolicyBreachRule> find(String code);

    void save(ManualPolicyBreachRule item);

    boolean remove(String code);

    List<ManualPolicyBreachRule> list();
}
