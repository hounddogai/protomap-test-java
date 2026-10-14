package com.acme.finance.spendctl.policybreach.plan;

import java.util.List;
import java.util.Optional;

/** Keeps batched policy breach overrides by code. */
public interface BatchedPolicyBreachOverrideStore {
    Optional<BatchedPolicyBreachOverride> find(String code);

    void save(BatchedPolicyBreachOverride item);

    boolean remove(String code);

    List<BatchedPolicyBreachOverride> list();
}
