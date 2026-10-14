package com.acme.finance.investor.fund.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps rolling fund tiers by code. */
public interface RollingFundTierStore {
    Optional<RollingFundTier> find(String code);

    void save(RollingFundTier item);

    boolean remove(String code);

    List<RollingFundTier> list();
}
