package com.acme.finance.closeops.journal.journalmapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveJournalMappingStores {
    private AdaptiveJournalMappingStores() {}

    public static AdaptiveJournalMappingStore newMemoryAdaptiveJournalMappingStore() {
        return new MemoryAdaptiveJournalMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveJournalMappingStore newCachedAdaptiveJournalMappingStore(AdaptiveJournalMappingStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveJournalMappingStore(
                inner,
                Caches.<AdaptiveJournalMapping>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveJournalMapping> findAdaptiveJournalMappings(AdaptiveJournalMappingStore store, AdaptiveJournalMappingQuery query) {
        return query.apply(store.list());
    }
}
