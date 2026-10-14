package com.acme.finance.closeops.consolidation.consolidationtarget;

import java.util.List;
import java.util.Optional;

/** Keeps consolidation thresholds by code. */
public interface ConsolidationThresholdStore {
    Optional<ConsolidationThreshold> find(String code);

    void save(ConsolidationThreshold item);

    boolean remove(String code);

    List<ConsolidationThreshold> list();
}
