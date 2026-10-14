package com.acme.finance.fpna.driver.metric;

import java.util.List;
import java.util.Optional;

/** Keeps driver targets by code. */
public interface DriverTargetStore {
    Optional<DriverTarget> find(String code);

    void save(DriverTarget item);

    boolean remove(String code);

    List<DriverTarget> list();
}
