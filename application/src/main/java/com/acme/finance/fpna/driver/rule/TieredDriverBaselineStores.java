package com.acme.finance.fpna.driver.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredDriverBaselineStores {
    private TieredDriverBaselineStores() {}

    public static TieredDriverBaselineStore newMemoryTieredDriverBaselineStore() {
        return new MemoryTieredDriverBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredDriverBaselineStore newCachedTieredDriverBaselineStore(TieredDriverBaselineStore inner, int ttl, Clock clock) {
        return new CachedTieredDriverBaselineStore(
                inner,
                Caches.<TieredDriverBaseline>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<TieredDriverBaseline> findTieredDriverBaselines(TieredDriverBaselineStore store, TieredDriverBaselineQuery query) {
        return query.apply(store.list());
    }
}
