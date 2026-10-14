package com.acme.finance.leasing.remeasurement.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps manual remeasurement policies by code. */
public interface ManualRemeasurementPolicyStore {
    Optional<ManualRemeasurementPolicy> find(String code);

    void save(ManualRemeasurementPolicy item);

    boolean remove(String code);

    List<ManualRemeasurementPolicy> list();
}
