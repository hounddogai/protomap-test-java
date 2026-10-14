package com.acme.finance.leasing.remeasurement.rule;

import java.util.List;
import java.util.Optional;

/** Keeps remeasurement rules by code. */
public interface RemeasurementRuleStore {
    Optional<RemeasurementRule> find(String code);

    void save(RemeasurementRule item);

    boolean remove(String code);

    List<RemeasurementRule> list();
}
