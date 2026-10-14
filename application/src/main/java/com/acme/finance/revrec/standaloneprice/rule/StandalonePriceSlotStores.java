package com.acme.finance.revrec.standaloneprice.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StandalonePriceSlotStores {
    private StandalonePriceSlotStores() {}

    public static StandalonePriceSlotStore newMemoryStandalonePriceSlotStore() {
        return new MemoryStandalonePriceSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static StandalonePriceSlotStore newCachedStandalonePriceSlotStore(StandalonePriceSlotStore inner, int ttl, Clock clock) {
        return new CachedStandalonePriceSlotStore(
                inner,
                Caches.<StandalonePriceSlot>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<StandalonePriceSlot> findStandalonePriceSlots(StandalonePriceSlotStore store, StandalonePriceSlotQuery query) {
        return query.apply(store.list());
    }
}
