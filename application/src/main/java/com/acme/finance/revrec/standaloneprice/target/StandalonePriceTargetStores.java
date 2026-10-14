package com.acme.finance.revrec.standaloneprice.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StandalonePriceTargetStores {
    private StandalonePriceTargetStores() {}

    public static StandalonePriceTargetStore newMemoryStandalonePriceTargetStore() {
        return new MemoryStandalonePriceTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static StandalonePriceTargetStore newCachedStandalonePriceTargetStore(StandalonePriceTargetStore inner, int ttl, Clock clock) {
        return new CachedStandalonePriceTargetStore(
                inner,
                Caches.<StandalonePriceTarget>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<StandalonePriceTarget> findStandalonePriceTargets(StandalonePriceTargetStore store, StandalonePriceTargetQuery query) {
        return query.apply(store.list());
    }
}
