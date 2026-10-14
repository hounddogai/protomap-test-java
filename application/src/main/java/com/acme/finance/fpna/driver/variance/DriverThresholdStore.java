package com.acme.finance.fpna.driver.variance;

import java.util.List;
import java.util.Optional;

/** Keeps driver thresholds by code. */
public interface DriverThresholdStore {
    Optional<DriverThreshold> find(String code);

    void save(DriverThreshold item);

    boolean remove(String code);

    List<DriverThreshold> list();
}
