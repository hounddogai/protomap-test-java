package com.acme.finance.closeops.journal.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveJournalAdjustmentStores {
    private AdaptiveJournalAdjustmentStores() {}

    public static AdaptiveJournalAdjustmentStore newMemoryAdaptiveJournalAdjustmentStore() {
        return new MemoryAdaptiveJournalAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveJournalAdjustmentStore newCachedAdaptiveJournalAdjustmentStore(AdaptiveJournalAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveJournalAdjustmentStore(
                inner,
                Caches.<AdaptiveJournalAdjustment>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveJournalAdjustment> findAdaptiveJournalAdjustments(AdaptiveJournalAdjustmentStore store, AdaptiveJournalAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
