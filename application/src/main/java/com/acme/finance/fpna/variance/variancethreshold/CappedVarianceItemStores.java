package com.acme.finance.fpna.variance.variancethreshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedVarianceItemStores {
    private CappedVarianceItemStores() {}

    public static CappedVarianceItemStore newMemoryCappedVarianceItemStore() {
        return new MemoryCappedVarianceItemStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedVarianceItemStore newCachedCappedVarianceItemStore(CappedVarianceItemStore inner, int ttl, Clock clock) {
        return new CachedCappedVarianceItemStore(inner, Caches.<CappedVarianceItem>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<CappedVarianceItem> findCappedVarianceItems(CappedVarianceItemStore store, CappedVarianceItemQuery query) {
        return query.apply(store.list());
    }
}
