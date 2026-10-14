package com.acme.finance.investor.nav.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps weighted nav thresholds by code. */
public interface WeightedNavThresholdStore {
    Optional<WeightedNavThreshold> find(String code);

    void save(WeightedNavThreshold item);

    boolean remove(String code);

    List<WeightedNavThreshold> list();
}
