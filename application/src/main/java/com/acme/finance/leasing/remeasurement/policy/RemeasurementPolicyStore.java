package com.acme.finance.leasing.remeasurement.policy;

import java.util.List;
import java.util.Optional;

/** Keeps remeasurement policies by code. */
public interface RemeasurementPolicyStore {
    Optional<RemeasurementPolicy> find(String code);

    void save(RemeasurementPolicy item);

    boolean remove(String code);

    List<RemeasurementPolicy> list();
}
