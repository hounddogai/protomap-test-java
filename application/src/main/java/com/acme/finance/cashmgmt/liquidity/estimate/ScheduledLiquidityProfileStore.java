package com.acme.finance.cashmgmt.liquidity.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled liquidity profiles by code. */
public interface ScheduledLiquidityProfileStore {
    Optional<ScheduledLiquidityProfile> find(String code);

    void save(ScheduledLiquidityProfile item);

    boolean remove(String code);

    List<ScheduledLiquidityProfile> list();
}
