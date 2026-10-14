package com.acme.finance.fpna.driver.tier;

import java.util.List;
import java.util.Optional;

/** Keeps weighted driver tiers by code. */
public interface WeightedDriverTierStore {
    Optional<WeightedDriverTier> find(String code);

    void save(WeightedDriverTier item);

    boolean remove(String code);

    List<WeightedDriverTier> list();
}
