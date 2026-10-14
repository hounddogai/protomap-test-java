package com.acme.finance.spendctl.policybreach.breachforecast;

import java.util.List;
import java.util.Optional;

/** Keeps policy breach tiers by code. */
public interface PolicyBreachTierStore {
    Optional<PolicyBreachTier> find(String code);

    void save(PolicyBreachTier item);

    boolean remove(String code);

    List<PolicyBreachTier> list();
}
