package com.acme.finance.investor.fund.tier;

import java.util.List;
import java.util.Optional;

/** Keeps tiered fund tiers by code. */
public interface TieredFundTierStore {
    Optional<TieredFundTier> find(String code);

    void save(TieredFundTier item);

    boolean remove(String code);

    List<TieredFundTier> list();
}
