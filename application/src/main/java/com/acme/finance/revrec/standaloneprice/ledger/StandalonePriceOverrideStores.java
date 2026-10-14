package com.acme.finance.revrec.standaloneprice.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StandalonePriceOverrideStores {
    private StandalonePriceOverrideStores() {}

    public static StandalonePriceOverrideStore newMemoryStandalonePriceOverrideStore() {
        return new MemoryStandalonePriceOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static StandalonePriceOverrideStore newCachedStandalonePriceOverrideStore(StandalonePriceOverrideStore inner, int ttl, Clock clock) {
        return new CachedStandalonePriceOverrideStore(
                inner,
                Caches.<StandalonePriceOverride>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<StandalonePriceOverride> findStandalonePriceOverrides(StandalonePriceOverrideStore store, StandalonePriceOverrideQuery query) {
        return query.apply(store.list());
    }
}
