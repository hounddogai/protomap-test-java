package com.acme.finance.fpna.driver.driveroverride;

import java.util.List;
import java.util.Optional;

/** Keeps tiered driver overrides by code. */
public interface TieredDriverOverrideStore {
    Optional<TieredDriverOverride> find(String code);

    void save(TieredDriverOverride item);

    boolean remove(String code);

    List<TieredDriverOverride> list();
}
