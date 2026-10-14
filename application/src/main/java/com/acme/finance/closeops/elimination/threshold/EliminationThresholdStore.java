package com.acme.finance.closeops.elimination.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps elimination thresholds by code. */
public interface EliminationThresholdStore {
    Optional<EliminationThreshold> find(String code);

    void save(EliminationThreshold item);

    boolean remove(String code);

    List<EliminationThreshold> list();
}
