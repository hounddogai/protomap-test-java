package com.acme.finance.spendctl.policybreach.draft;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled policy breach rules by code. */
public interface ScheduledPolicyBreachRuleStore {
    Optional<ScheduledPolicyBreachRule> find(String code);

    void save(ScheduledPolicyBreachRule item);

    boolean remove(String code);

    List<ScheduledPolicyBreachRule> list();
}
