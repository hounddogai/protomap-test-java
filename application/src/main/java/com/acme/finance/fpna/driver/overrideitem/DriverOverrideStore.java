package com.acme.finance.fpna.driver.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps driver overrides by code. */
public interface DriverOverrideStore {
    Optional<DriverOverride> find(String code);

    void save(DriverOverride item);

    boolean remove(String code);

    List<DriverOverride> list();
}
