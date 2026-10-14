package com.acme.finance.cashmgmt.cashposition.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyCashPositionQuotaStores {
    private LegacyCashPositionQuotaStores() {}

    public static LegacyCashPositionQuotaStore newMemoryLegacyCashPositionQuotaStore() {
        return new MemoryLegacyCashPositionQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyCashPositionQuotaStore newCachedLegacyCashPositionQuotaStore(LegacyCashPositionQuotaStore inner, int ttl, Clock clock) {
        return new CachedLegacyCashPositionQuotaStore(
                inner,
                Caches.<LegacyCashPositionQuota>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<LegacyCashPositionQuota> findLegacyCashPositionQuotas(LegacyCashPositionQuotaStore store, LegacyCashPositionQuotaQuery query) {
        return query.apply(store.list());
    }
}
