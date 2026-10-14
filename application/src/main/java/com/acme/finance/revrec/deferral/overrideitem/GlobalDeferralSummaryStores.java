package com.acme.finance.revrec.deferral.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalDeferralSummaryStores {
    private GlobalDeferralSummaryStores() {}

    public static GlobalDeferralSummaryStore newMemoryGlobalDeferralSummaryStore() {
        return new MemoryGlobalDeferralSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalDeferralSummaryStore newCachedGlobalDeferralSummaryStore(GlobalDeferralSummaryStore inner, int ttl, Clock clock) {
        return new CachedGlobalDeferralSummaryStore(
                inner,
                Caches.<GlobalDeferralSummary>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<GlobalDeferralSummary> findGlobalDeferralSummaries(GlobalDeferralSummaryStore store, GlobalDeferralSummaryQuery query) {
        return query.apply(store.list());
    }
}
