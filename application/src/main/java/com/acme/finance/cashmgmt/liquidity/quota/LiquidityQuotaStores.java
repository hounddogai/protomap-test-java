package com.acme.finance.cashmgmt.liquidity.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LiquidityQuotaStores {
    private LiquidityQuotaStores() {}

    public static LiquidityQuotaStore newMemoryLiquidityQuotaStore() {
        return new MemoryLiquidityQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static LiquidityQuotaStore newCachedLiquidityQuotaStore(LiquidityQuotaStore inner, int ttl, Clock clock) {
        return new CachedLiquidityQuotaStore(inner, Caches.<LiquidityQuota>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<LiquidityQuota> findLiquidityQuotas(LiquidityQuotaStore store, LiquidityQuotaQuery query) {
        return query.apply(store.list());
    }
}
