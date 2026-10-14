package com.acme.finance.taxops.provision.metric;

import java.util.List;
import java.util.Optional;

/** Keeps provision plans by code. */
public interface ProvisionPlanStore {
    Optional<ProvisionPlan> find(String code);

    void save(ProvisionPlan item);

    boolean remove(String code);

    List<ProvisionPlan> list();
}
