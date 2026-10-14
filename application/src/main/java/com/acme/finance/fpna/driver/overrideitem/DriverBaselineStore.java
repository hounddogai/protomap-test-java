package com.acme.finance.fpna.driver.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps driver baselines by code. */
public interface DriverBaselineStore {
    Optional<DriverBaseline> find(String code);

    void save(DriverBaseline item);

    boolean remove(String code);

    List<DriverBaseline> list();
}
