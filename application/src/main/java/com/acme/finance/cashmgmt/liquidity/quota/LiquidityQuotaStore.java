package com.acme.finance.cashmgmt.liquidity.quota;

import java.util.List;
import java.util.Optional;

/** Keeps liquidity quotas by code. */
public interface LiquidityQuotaStore {
    Optional<LiquidityQuota> find(String code);

    void save(LiquidityQuota item);

    boolean remove(String code);

    List<LiquidityQuota> list();
}
