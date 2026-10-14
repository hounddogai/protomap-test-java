package com.acme.finance.taxops.filing.segment;

import java.util.List;
import java.util.Optional;

/** Keeps legacy filing thresholds by code. */
public interface LegacyFilingThresholdStore {
    Optional<LegacyFilingThreshold> find(String code);

    void save(LegacyFilingThreshold item);

    boolean remove(String code);

    List<LegacyFilingThreshold> list();
}
