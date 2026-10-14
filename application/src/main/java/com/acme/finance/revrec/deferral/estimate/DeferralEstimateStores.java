package com.acme.finance.revrec.deferral.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DeferralEstimateStores {
    private DeferralEstimateStores() {}

    public static DeferralEstimateStore newMemoryDeferralEstimateStore() {
        return new MemoryDeferralEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static DeferralEstimateStore newCachedDeferralEstimateStore(DeferralEstimateStore inner, int ttl, Clock clock) {
        return new CachedDeferralEstimateStore(inner, Caches.<DeferralEstimate>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<DeferralEstimate> findDeferralEstimates(DeferralEstimateStore store, DeferralEstimateQuery query) {
        return query.apply(store.list());
    }
}
