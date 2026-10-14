package com.acme.finance.taxops.provision.provisionthreshold;

import java.util.List;
import java.util.Optional;

/** Keeps strict provision thresholds by code. */
public interface StrictProvisionThresholdStore {
    Optional<StrictProvisionThreshold> find(String code);

    void save(StrictProvisionThreshold item);

    boolean remove(String code);

    List<StrictProvisionThreshold> list();
}
