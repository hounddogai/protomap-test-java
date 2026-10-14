package com.acme.finance.fpna.driver.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps driver mappings by code. */
public interface DriverMappingStore {
    Optional<DriverMapping> find(String code);

    void save(DriverMapping item);

    boolean remove(String code);

    List<DriverMapping> list();
}
