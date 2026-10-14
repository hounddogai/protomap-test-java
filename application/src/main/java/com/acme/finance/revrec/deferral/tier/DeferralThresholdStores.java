package com.acme.finance.revrec.deferral.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DeferralThresholdStores {
    private DeferralThresholdStores() {}

    public static DeferralThresholdStore newMemoryDeferralThresholdStore() {
        return new MemoryDeferralThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static DeferralThresholdStore newCachedDeferralThresholdStore(DeferralThresholdStore inner, int ttl, Clock clock) {
        return new CachedDeferralThresholdStore(inner, Caches.<DeferralThreshold>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<DeferralThreshold> findDeferralThresholds(DeferralThresholdStore store, DeferralThresholdQuery query) {
        return query.apply(store.list());
    }
}
