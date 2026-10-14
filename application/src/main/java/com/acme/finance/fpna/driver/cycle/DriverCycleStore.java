package com.acme.finance.fpna.driver.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps driver cycles by code. */
public interface DriverCycleStore {
    Optional<DriverCycle> find(String code);

    void save(DriverCycle item);

    boolean remove(String code);

    List<DriverCycle> list();
}
