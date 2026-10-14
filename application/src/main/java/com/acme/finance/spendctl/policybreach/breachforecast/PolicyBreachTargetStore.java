package com.acme.finance.spendctl.policybreach.breachforecast;

import java.util.List;
import java.util.Optional;

/** Keeps policy breach targets by code. */
public interface PolicyBreachTargetStore {
    Optional<PolicyBreachTarget> find(String code);

    void save(PolicyBreachTarget item);

    boolean remove(String code);

    List<PolicyBreachTarget> list();
}
