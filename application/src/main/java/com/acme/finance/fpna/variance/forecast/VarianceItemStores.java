package com.acme.finance.fpna.variance.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VarianceItemStores {
    private VarianceItemStores() {}

    public static VarianceItemStore newMemoryVarianceItemStore() {
        return new MemoryVarianceItemStore(new HashMap<>(), new ArrayList<>());
    }

    public static VarianceItemStore newCachedVarianceItemStore(VarianceItemStore inner, int ttl, Clock clock) {
        return new CachedVarianceItemStore(inner, Caches.<VarianceItem>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<VarianceItem> findVarianceItems(VarianceItemStore store, VarianceItemQuery query) {
        return query.apply(store.list());
    }
}
