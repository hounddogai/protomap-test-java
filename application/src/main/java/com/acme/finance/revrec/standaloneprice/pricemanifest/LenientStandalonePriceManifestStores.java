package com.acme.finance.revrec.standaloneprice.pricemanifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientStandalonePriceManifestStores {
    private LenientStandalonePriceManifestStores() {}

    public static LenientStandalonePriceManifestStore newMemoryLenientStandalonePriceManifestStore() {
        return new MemoryLenientStandalonePriceManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientStandalonePriceManifestStore newCachedLenientStandalonePriceManifestStore(LenientStandalonePriceManifestStore inner, int ttl, Clock clock) {
        return new CachedLenientStandalonePriceManifestStore(
                inner,
                Caches.<LenientStandalonePriceManifest>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<LenientStandalonePriceManifest> findLenientStandalonePriceManifests(LenientStandalonePriceManifestStore store, LenientStandalonePriceManifestQuery query) {
        return query.apply(store.list());
    }
}
