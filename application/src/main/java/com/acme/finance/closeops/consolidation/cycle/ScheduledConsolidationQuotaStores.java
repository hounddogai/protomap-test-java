package com.acme.finance.closeops.consolidation.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledConsolidationQuotaStores {
    private ScheduledConsolidationQuotaStores() {}

    public static ScheduledConsolidationQuotaStore newMemoryScheduledConsolidationQuotaStore() {
        return new MemoryScheduledConsolidationQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledConsolidationQuotaStore newCachedScheduledConsolidationQuotaStore(ScheduledConsolidationQuotaStore inner, int ttl, Clock clock) {
        return new CachedScheduledConsolidationQuotaStore(
                inner,
                Caches.<ScheduledConsolidationQuota>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledConsolidationQuota> findScheduledConsolidationQuotas(ScheduledConsolidationQuotaStore store, ScheduledConsolidationQuotaQuery query) {
        return query.apply(store.list());
    }
}
