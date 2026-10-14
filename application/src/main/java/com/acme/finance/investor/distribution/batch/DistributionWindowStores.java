package com.acme.finance.investor.distribution.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DistributionWindowStores {
    private DistributionWindowStores() {}

    public static DistributionWindowStore newMemoryDistributionWindowStore() {
        return new MemoryDistributionWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static DistributionWindowStore newCachedDistributionWindowStore(DistributionWindowStore inner, int ttl, Clock clock) {
        return new CachedDistributionWindowStore(inner, Caches.<DistributionWindow>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<DistributionWindow> findDistributionWindows(DistributionWindowStore store, DistributionWindowQuery query) {
        return query.apply(store.list());
    }
}
