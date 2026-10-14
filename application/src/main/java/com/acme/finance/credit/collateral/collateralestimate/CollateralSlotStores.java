package com.acme.finance.credit.collateral.collateralestimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CollateralSlotStores {
    private CollateralSlotStores() {}

    public static CollateralSlotStore newMemoryCollateralSlotStore() {
        return new MemoryCollateralSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static CollateralSlotStore newCachedCollateralSlotStore(CollateralSlotStore inner, int ttl, Clock clock) {
        return new CachedCollateralSlotStore(inner, Caches.<CollateralSlot>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<CollateralSlot> findCollateralSlots(CollateralSlotStore store, CollateralSlotQuery query) {
        return query.apply(store.list());
    }
}
