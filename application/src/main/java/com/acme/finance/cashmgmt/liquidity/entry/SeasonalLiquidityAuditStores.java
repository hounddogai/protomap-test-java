package com.acme.finance.cashmgmt.liquidity.entry;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalLiquidityAuditStores {
    private SeasonalLiquidityAuditStores() {}

    public static SeasonalLiquidityAuditStore newMemorySeasonalLiquidityAuditStore() {
        return new MemorySeasonalLiquidityAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalLiquidityAuditStore newCachedSeasonalLiquidityAuditStore(SeasonalLiquidityAuditStore inner, int ttl, Clock clock) {
        return new CachedSeasonalLiquidityAuditStore(
                inner,
                Caches.<SeasonalLiquidityAudit>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalLiquidityAudit> findSeasonalLiquidityAudits(SeasonalLiquidityAuditStore store, SeasonalLiquidityAuditQuery query) {
        return query.apply(store.list());
    }
}
