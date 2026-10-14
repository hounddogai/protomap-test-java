package com.acme.finance.fpna.driver.driveroverride;

import java.util.List;
import java.util.Optional;

/** Keeps driver variances by code. */
public interface DriverVarianceStore {
    Optional<DriverVariance> find(String code);

    void save(DriverVariance item);

    boolean remove(String code);

    List<DriverVariance> list();
}
