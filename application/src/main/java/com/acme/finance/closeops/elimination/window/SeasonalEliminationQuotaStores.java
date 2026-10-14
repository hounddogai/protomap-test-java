package com.acme.finance.closeops.elimination.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalEliminationQuotaStores {
    private SeasonalEliminationQuotaStores() {}

    public static SeasonalEliminationQuotaStore newMemorySeasonalEliminationQuotaStore() {
        return new MemorySeasonalEliminationQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalEliminationQuotaStore newCachedSeasonalEliminationQuotaStore(SeasonalEliminationQuotaStore inner, int ttl, Clock clock) {
        return new CachedSeasonalEliminationQuotaStore(
                inner,
                Caches.<SeasonalEliminationQuota>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalEliminationQuota> findSeasonalEliminationQuotas(SeasonalEliminationQuotaStore store, SeasonalEliminationQuotaQuery query) {
        return query.apply(store.list());
    }
}
