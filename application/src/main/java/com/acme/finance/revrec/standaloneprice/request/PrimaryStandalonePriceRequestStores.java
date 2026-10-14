package com.acme.finance.revrec.standaloneprice.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryStandalonePriceRequestStores {
    private PrimaryStandalonePriceRequestStores() {}

    public static PrimaryStandalonePriceRequestStore newMemoryPrimaryStandalonePriceRequestStore() {
        return new MemoryPrimaryStandalonePriceRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryStandalonePriceRequestStore newCachedPrimaryStandalonePriceRequestStore(PrimaryStandalonePriceRequestStore inner, int ttl, Clock clock) {
        return new CachedPrimaryStandalonePriceRequestStore(
                inner,
                Caches.<PrimaryStandalonePriceRequest>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryStandalonePriceRequest> findPrimaryStandalonePriceRequests(PrimaryStandalonePriceRequestStore store, PrimaryStandalonePriceRequestQuery query) {
        return query.apply(store.list());
    }
}
