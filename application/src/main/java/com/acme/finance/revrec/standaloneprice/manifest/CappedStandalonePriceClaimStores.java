package com.acme.finance.revrec.standaloneprice.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedStandalonePriceClaimStores {
    private CappedStandalonePriceClaimStores() {}

    public static CappedStandalonePriceClaimStore newMemoryCappedStandalonePriceClaimStore() {
        return new MemoryCappedStandalonePriceClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedStandalonePriceClaimStore newCachedCappedStandalonePriceClaimStore(CappedStandalonePriceClaimStore inner, int ttl, Clock clock) {
        return new CachedCappedStandalonePriceClaimStore(
                inner,
                Caches.<CappedStandalonePriceClaim>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<CappedStandalonePriceClaim> findCappedStandalonePriceClaims(CappedStandalonePriceClaimStore store, CappedStandalonePriceClaimQuery query) {
        return query.apply(store.list());
    }
}
