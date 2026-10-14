package com.acme.finance.spendctl.policybreach.draft;

import java.util.List;
import java.util.Optional;

/** Keeps manual policy breach overrides by code. */
public interface ManualPolicyBreachOverrideStore {
    Optional<ManualPolicyBreachOverride> find(String code);

    void save(ManualPolicyBreachOverride item);

    boolean remove(String code);

    List<ManualPolicyBreachOverride> list();
}
