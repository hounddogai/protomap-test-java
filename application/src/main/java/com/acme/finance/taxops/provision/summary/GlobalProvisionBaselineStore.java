package com.acme.finance.taxops.provision.summary;

import java.util.List;
import java.util.Optional;

/** Keeps global provision baselines by code. */
public interface GlobalProvisionBaselineStore {
    Optional<GlobalProvisionBaseline> find(String code);

    void save(GlobalProvisionBaseline item);

    boolean remove(String code);

    List<GlobalProvisionBaseline> list();
}
