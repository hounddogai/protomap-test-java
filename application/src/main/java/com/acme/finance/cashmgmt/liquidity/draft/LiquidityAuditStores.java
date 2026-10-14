package com.acme.finance.cashmgmt.liquidity.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LiquidityAuditStores {
    private LiquidityAuditStores() {}

    public static LiquidityAuditStore newMemoryLiquidityAuditStore() {
        return new MemoryLiquidityAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static LiquidityAuditStore newCachedLiquidityAuditStore(LiquidityAuditStore inner, int ttl, Clock clock) {
        return new CachedLiquidityAuditStore(inner, Caches.<LiquidityAudit>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<LiquidityAudit> findLiquidityAudits(LiquidityAuditStore store, LiquidityAuditQuery query) {
        return query.apply(store.list());
    }
}
