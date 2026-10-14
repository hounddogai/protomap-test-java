package com.acme.finance.regreport.filing.tier;

import java.util.List;
import java.util.Optional;

/** Keeps tiered filing tiers by code. */
public interface TieredFilingTierStore {
    Optional<TieredFilingTier> find(String code);

    void save(TieredFilingTier item);

    boolean remove(String code);

    List<TieredFilingTier> list();
}
