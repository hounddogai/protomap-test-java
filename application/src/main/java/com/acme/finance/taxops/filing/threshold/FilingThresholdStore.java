package com.acme.finance.taxops.filing.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps filing thresholds by code. */
public interface FilingThresholdStore {
    Optional<FilingThreshold> find(String code);

    void save(FilingThreshold item);

    boolean remove(String code);

    List<FilingThreshold> list();
}
