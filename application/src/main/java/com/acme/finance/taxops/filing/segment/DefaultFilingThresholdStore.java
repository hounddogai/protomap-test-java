package com.acme.finance.taxops.filing.segment;

import java.util.List;
import java.util.Optional;

/** Keeps default filing thresholds by code. */
public interface DefaultFilingThresholdStore {
    Optional<DefaultFilingThreshold> find(String code);

    void save(DefaultFilingThreshold item);

    boolean remove(String code);

    List<DefaultFilingThreshold> list();
}
