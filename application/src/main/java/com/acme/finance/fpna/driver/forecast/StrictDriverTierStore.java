package com.acme.finance.fpna.driver.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps strict driver tiers by code. */
public interface StrictDriverTierStore {
    Optional<StrictDriverTier> find(String code);

    void save(StrictDriverTier item);

    boolean remove(String code);

    List<StrictDriverTier> list();
}
