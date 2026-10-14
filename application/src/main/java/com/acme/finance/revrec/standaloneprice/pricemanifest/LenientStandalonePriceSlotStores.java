package com.acme.finance.revrec.standaloneprice.pricemanifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientStandalonePriceSlotStores {
    private LenientStandalonePriceSlotStores() {}

    public static LenientStandalonePriceSlotStore newMemoryLenientStandalonePriceSlotStore() {
        return new MemoryLenientStandalonePriceSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientStandalonePriceSlotStore newCachedLenientStandalonePriceSlotStore(LenientStandalonePriceSlotStore inner, int ttl, Clock clock) {
        return new CachedLenientStandalonePriceSlotStore(
                inner,
                Caches.<LenientStandalonePriceSlot>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<LenientStandalonePriceSlot> findLenientStandalonePriceSlots(LenientStandalonePriceSlotStore store, LenientStandalonePriceSlotQuery query) {
        return query.apply(store.list());
    }
}
