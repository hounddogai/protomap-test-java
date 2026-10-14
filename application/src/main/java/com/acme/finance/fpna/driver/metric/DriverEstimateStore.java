package com.acme.finance.fpna.driver.metric;

import java.util.List;
import java.util.Optional;

/** Keeps driver estimates by code. */
public interface DriverEstimateStore {
    Optional<DriverEstimate> find(String code);

    void save(DriverEstimate item);

    boolean remove(String code);

    List<DriverEstimate> list();
}
