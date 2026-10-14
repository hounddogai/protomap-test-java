package com.acme.finance.investor.nav.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredNavThresholdStores {
    private TieredNavThresholdStores() {}

    public static TieredNavThresholdStore newMemoryTieredNavThresholdStore() {
        return new MemoryTieredNavThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredNavThresholdStore newCachedTieredNavThresholdStore(TieredNavThresholdStore inner, int ttl, Clock clock) {
        return new CachedTieredNavThresholdStore(inner, Caches.<TieredNavThreshold>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<TieredNavThreshold> findTieredNavThresholds(TieredNavThresholdStore store, TieredNavThresholdQuery query) {
        return query.apply(store.list());
    }
}
