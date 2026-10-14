package com.acme.finance.revrec.standaloneprice.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StandalonePriceClaimStores {
    private StandalonePriceClaimStores() {}

    public static StandalonePriceClaimStore newMemoryStandalonePriceClaimStore() {
        return new MemoryStandalonePriceClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static StandalonePriceClaimStore newCachedStandalonePriceClaimStore(StandalonePriceClaimStore inner, int ttl, Clock clock) {
        return new CachedStandalonePriceClaimStore(
                inner,
                Caches.<StandalonePriceClaim>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<StandalonePriceClaim> findStandalonePriceClaims(StandalonePriceClaimStore store, StandalonePriceClaimQuery query) {
        return query.apply(store.list());
    }
}
