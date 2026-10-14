package com.acme.finance.leasing.renewal.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RenewalThresholdStores {
    private RenewalThresholdStores() {}

    public static RenewalThresholdStore newMemoryRenewalThresholdStore() {
        return new MemoryRenewalThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static RenewalThresholdStore newCachedRenewalThresholdStore(RenewalThresholdStore inner, int ttl, Clock clock) {
        return new CachedRenewalThresholdStore(inner, Caches.<RenewalThreshold>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<RenewalThreshold> findRenewalThresholds(RenewalThresholdStore store, RenewalThresholdQuery query) {
        return query.apply(store.list());
    }
}
