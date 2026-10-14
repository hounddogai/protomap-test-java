package com.acme.finance.taxops.provision.metric;

import java.util.List;
import java.util.Optional;

/** Keeps provision baselines by code. */
public interface ProvisionBaselineStore {
    Optional<ProvisionBaseline> find(String code);

    void save(ProvisionBaseline item);

    boolean remove(String code);

    List<ProvisionBaseline> list();
}
