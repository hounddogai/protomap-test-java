package com.acme.finance.leasing.lease.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps lease thresholds by code. */
public interface LeaseThresholdStore {
    Optional<LeaseThreshold> find(String code);

    void save(LeaseThreshold item);

    boolean remove(String code);

    List<LeaseThreshold> list();
}
