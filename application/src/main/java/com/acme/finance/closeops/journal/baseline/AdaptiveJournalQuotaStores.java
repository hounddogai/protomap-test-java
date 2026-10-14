package com.acme.finance.closeops.journal.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveJournalQuotaStores {
    private AdaptiveJournalQuotaStores() {}

    public static AdaptiveJournalQuotaStore newMemoryAdaptiveJournalQuotaStore() {
        return new MemoryAdaptiveJournalQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveJournalQuotaStore newCachedAdaptiveJournalQuotaStore(AdaptiveJournalQuotaStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveJournalQuotaStore(
                inner,
                Caches.<AdaptiveJournalQuota>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveJournalQuota> findAdaptiveJournalQuotas(AdaptiveJournalQuotaStore store, AdaptiveJournalQuotaQuery query) {
        return query.apply(store.list());
    }
}
