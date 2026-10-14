package com.acme.finance.revrec.standaloneprice.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalStandalonePriceSlotStores {
    private GlobalStandalonePriceSlotStores() {}

    public static GlobalStandalonePriceSlotStore newMemoryGlobalStandalonePriceSlotStore() {
        return new MemoryGlobalStandalonePriceSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalStandalonePriceSlotStore newCachedGlobalStandalonePriceSlotStore(GlobalStandalonePriceSlotStore inner, int ttl, Clock clock) {
        return new CachedGlobalStandalonePriceSlotStore(
                inner,
                Caches.<GlobalStandalonePriceSlot>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<GlobalStandalonePriceSlot> findGlobalStandalonePriceSlots(GlobalStandalonePriceSlotStore store, GlobalStandalonePriceSlotQuery query) {
        return query.apply(store.list());
    }
}
