package com.acme.finance.spendctl.policybreach.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps primary policy breach overrides by code. */
public interface PrimaryPolicyBreachOverrideStore {
    Optional<PrimaryPolicyBreachOverride> find(String code);

    void save(PrimaryPolicyBreachOverride item);

    boolean remove(String code);

    List<PrimaryPolicyBreachOverride> list();
}
