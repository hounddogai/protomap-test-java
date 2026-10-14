package com.acme.finance.regreport.statutoryreturn.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps statutory return thresholds by code. */
public interface StatutoryReturnThresholdStore {
    Optional<StatutoryReturnThreshold> find(String code);

    void save(StatutoryReturnThreshold item);

    boolean remove(String code);

    List<StatutoryReturnThreshold> list();
}
