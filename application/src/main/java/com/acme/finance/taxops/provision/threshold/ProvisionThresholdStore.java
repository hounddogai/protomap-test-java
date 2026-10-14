package com.acme.finance.taxops.provision.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps provision thresholds by code. */
public interface ProvisionThresholdStore {
    Optional<ProvisionThreshold> find(String code);

    void save(ProvisionThreshold item);

    boolean remove(String code);

    List<ProvisionThreshold> list();
}
