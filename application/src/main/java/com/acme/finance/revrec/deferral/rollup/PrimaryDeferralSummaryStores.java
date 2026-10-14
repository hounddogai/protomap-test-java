package com.acme.finance.revrec.deferral.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryDeferralSummaryStores {
    private PrimaryDeferralSummaryStores() {}

    public static PrimaryDeferralSummaryStore newMemoryPrimaryDeferralSummaryStore() {
        return new MemoryPrimaryDeferralSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryDeferralSummaryStore newCachedPrimaryDeferralSummaryStore(PrimaryDeferralSummaryStore inner, int ttl, Clock clock) {
        return new CachedPrimaryDeferralSummaryStore(
                inner,
                Caches.<PrimaryDeferralSummary>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryDeferralSummary> findPrimaryDeferralSummaries(PrimaryDeferralSummaryStore store, PrimaryDeferralSummaryQuery query) {
        return query.apply(store.list());
    }
}
