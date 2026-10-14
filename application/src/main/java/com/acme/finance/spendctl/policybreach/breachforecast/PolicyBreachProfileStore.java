package com.acme.finance.spendctl.policybreach.breachforecast;

import java.util.List;
import java.util.Optional;

/** Keeps policy breach profiles by code. */
public interface PolicyBreachProfileStore {
    Optional<PolicyBreachProfile> find(String code);

    void save(PolicyBreachProfile item);

    boolean remove(String code);

    List<PolicyBreachProfile> list();
}
