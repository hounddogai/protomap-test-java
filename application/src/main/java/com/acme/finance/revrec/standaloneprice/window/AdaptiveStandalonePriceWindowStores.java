package com.acme.finance.revrec.standaloneprice.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveStandalonePriceWindowStores {
    private AdaptiveStandalonePriceWindowStores() {}

    public static AdaptiveStandalonePriceWindowStore newMemoryAdaptiveStandalonePriceWindowStore() {
        return new MemoryAdaptiveStandalonePriceWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveStandalonePriceWindowStore newCachedAdaptiveStandalonePriceWindowStore(AdaptiveStandalonePriceWindowStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveStandalonePriceWindowStore(
                inner,
                Caches.<AdaptiveStandalonePriceWindow>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveStandalonePriceWindow> findAdaptiveStandalonePriceWindows(AdaptiveStandalonePriceWindowStore store, AdaptiveStandalonePriceWindowQuery query) {
        return query.apply(store.list());
    }
}
