package com.acme.finance.fpna.driver.tier;

import java.util.List;
import java.util.Optional;

/** Keeps primary driver overrides by code. */
public interface PrimaryDriverOverrideStore {
    Optional<PrimaryDriverOverride> find(String code);

    void save(PrimaryDriverOverride item);

    boolean remove(String code);

    List<PrimaryDriverOverride> list();
}
