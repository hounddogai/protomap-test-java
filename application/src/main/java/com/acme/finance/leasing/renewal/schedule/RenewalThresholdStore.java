package com.acme.finance.leasing.renewal.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps renewal thresholds by code. */
public interface RenewalThresholdStore {
    Optional<RenewalThreshold> find(String code);

    void save(RenewalThreshold item);

    boolean remove(String code);

    List<RenewalThreshold> list();
}
