package com.acme.finance.investor.fund.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps fund tiers by code. */
public interface FundTierStore {
    Optional<FundTier> find(String code);

    void save(FundTier item);

    boolean remove(String code);

    List<FundTier> list();
}
