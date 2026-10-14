package com.acme.finance.revrec.standaloneprice.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StandalonePriceDigestStores {
    private StandalonePriceDigestStores() {}

    public static StandalonePriceDigestStore newMemoryStandalonePriceDigestStore() {
        return new MemoryStandalonePriceDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static StandalonePriceDigestStore newCachedStandalonePriceDigestStore(StandalonePriceDigestStore inner, int ttl, Clock clock) {
        return new CachedStandalonePriceDigestStore(
                inner,
                Caches.<StandalonePriceDigest>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<StandalonePriceDigest> findStandalonePriceDigests(StandalonePriceDigestStore store, StandalonePriceDigestQuery query) {
        return query.apply(store.list());
    }
}
