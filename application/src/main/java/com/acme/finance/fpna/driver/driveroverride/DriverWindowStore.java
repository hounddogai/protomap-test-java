package com.acme.finance.fpna.driver.driveroverride;

import java.util.List;
import java.util.Optional;

/** Keeps driver windows by code. */
public interface DriverWindowStore {
    Optional<DriverWindow> find(String code);

    void save(DriverWindow item);

    boolean remove(String code);

    List<DriverWindow> list();
}
