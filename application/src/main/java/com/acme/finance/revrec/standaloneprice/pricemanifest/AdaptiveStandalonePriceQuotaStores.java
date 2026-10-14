package com.acme.finance.revrec.standaloneprice.pricemanifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveStandalonePriceQuotaStores {
    private AdaptiveStandalonePriceQuotaStores() {}

    public static AdaptiveStandalonePriceQuotaStore newMemoryAdaptiveStandalonePriceQuotaStore() {
        return new MemoryAdaptiveStandalonePriceQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveStandalonePriceQuotaStore newCachedAdaptiveStandalonePriceQuotaStore(AdaptiveStandalonePriceQuotaStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveStandalonePriceQuotaStore(
                inner,
                Caches.<AdaptiveStandalonePriceQuota>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveStandalonePriceQuota> findAdaptiveStandalonePriceQuotas(AdaptiveStandalonePriceQuotaStore store, AdaptiveStandalonePriceQuotaQuery query) {
        return query.apply(store.list());
    }
}
