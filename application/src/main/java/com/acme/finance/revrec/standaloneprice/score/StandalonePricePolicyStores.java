package com.acme.finance.revrec.standaloneprice.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StandalonePricePolicyStores {
    private StandalonePricePolicyStores() {}

    public static StandalonePricePolicyStore newMemoryStandalonePricePolicyStore() {
        return new MemoryStandalonePricePolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static StandalonePricePolicyStore newCachedStandalonePricePolicyStore(StandalonePricePolicyStore inner, int ttl, Clock clock) {
        return new CachedStandalonePricePolicyStore(
                inner,
                Caches.<StandalonePricePolicy>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<StandalonePricePolicy> findStandalonePricePolicies(StandalonePricePolicyStore store, StandalonePricePolicyQuery query) {
        return query.apply(store.list());
    }
}
