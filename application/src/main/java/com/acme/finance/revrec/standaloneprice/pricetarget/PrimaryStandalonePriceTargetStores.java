package com.acme.finance.revrec.standaloneprice.pricetarget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryStandalonePriceTargetStores {
    private PrimaryStandalonePriceTargetStores() {}

    public static PrimaryStandalonePriceTargetStore newMemoryPrimaryStandalonePriceTargetStore() {
        return new MemoryPrimaryStandalonePriceTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryStandalonePriceTargetStore newCachedPrimaryStandalonePriceTargetStore(PrimaryStandalonePriceTargetStore inner, int ttl, Clock clock) {
        return new CachedPrimaryStandalonePriceTargetStore(
                inner,
                Caches.<PrimaryStandalonePriceTarget>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryStandalonePriceTarget> findPrimaryStandalonePriceTargets(PrimaryStandalonePriceTargetStore store, PrimaryStandalonePriceTargetQuery query) {
        return query.apply(store.list());
    }
}
