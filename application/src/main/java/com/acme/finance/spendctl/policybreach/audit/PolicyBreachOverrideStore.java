package com.acme.finance.spendctl.policybreach.audit;

import java.util.List;
import java.util.Optional;

/** Keeps policy breach overrides by code. */
public interface PolicyBreachOverrideStore {
    Optional<PolicyBreachOverride> find(String code);

    void save(PolicyBreachOverride item);

    boolean remove(String code);

    List<PolicyBreachOverride> list();
}
