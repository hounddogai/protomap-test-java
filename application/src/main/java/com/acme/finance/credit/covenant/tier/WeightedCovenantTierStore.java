package com.acme.finance.credit.covenant.tier;

import java.util.List;
import java.util.Optional;

/** Keeps weighted covenant tiers by code. */
public interface WeightedCovenantTierStore {
    Optional<WeightedCovenantTier> find(String code);

    void save(WeightedCovenantTier item);

    boolean remove(String code);

    List<WeightedCovenantTier> list();
}
