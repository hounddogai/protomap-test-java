package com.acme.finance.revrec.standaloneprice.pricetarget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StandalonePriceWindowStores {
    private StandalonePriceWindowStores() {}

    public static StandalonePriceWindowStore newMemoryStandalonePriceWindowStore() {
        return new MemoryStandalonePriceWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static StandalonePriceWindowStore newCachedStandalonePriceWindowStore(StandalonePriceWindowStore inner, int ttl, Clock clock) {
        return new CachedStandalonePriceWindowStore(
                inner,
                Caches.<StandalonePriceWindow>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<StandalonePriceWindow> findStandalonePriceWindows(StandalonePriceWindowStore store, StandalonePriceWindowQuery query) {
        return query.apply(store.list());
    }
}
