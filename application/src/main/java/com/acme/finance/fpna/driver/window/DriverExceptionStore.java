package com.acme.finance.fpna.driver.window;

import java.util.List;
import java.util.Optional;

/** Keeps driver exceptions by code. */
public interface DriverExceptionStore {
    Optional<DriverException> find(String code);

    void save(DriverException item);

    boolean remove(String code);

    List<DriverException> list();
}
