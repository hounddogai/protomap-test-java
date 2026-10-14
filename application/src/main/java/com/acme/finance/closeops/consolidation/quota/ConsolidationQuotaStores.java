package com.acme.finance.closeops.consolidation.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ConsolidationQuotaStores {
    private ConsolidationQuotaStores() {}

    public static ConsolidationQuotaStore newMemoryConsolidationQuotaStore() {
        return new MemoryConsolidationQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static ConsolidationQuotaStore newCachedConsolidationQuotaStore(ConsolidationQuotaStore inner, int ttl, Clock clock) {
        return new CachedConsolidationQuotaStore(inner, Caches.<ConsolidationQuota>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<ConsolidationQuota> findConsolidationQuotas(ConsolidationQuotaStore store, ConsolidationQuotaQuery query) {
        return query.apply(store.list());
    }
}
