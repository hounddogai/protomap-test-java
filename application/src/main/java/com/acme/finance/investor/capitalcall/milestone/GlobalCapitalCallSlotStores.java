package com.acme.finance.investor.capitalcall.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalCapitalCallSlotStores {
    private GlobalCapitalCallSlotStores() {}

    public static GlobalCapitalCallSlotStore newMemoryGlobalCapitalCallSlotStore() {
        return new MemoryGlobalCapitalCallSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalCapitalCallSlotStore newCachedGlobalCapitalCallSlotStore(GlobalCapitalCallSlotStore inner, int ttl, Clock clock) {
        return new CachedGlobalCapitalCallSlotStore(
                inner,
                Caches.<GlobalCapitalCallSlot>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<GlobalCapitalCallSlot> findGlobalCapitalCallSlots(GlobalCapitalCallSlotStore store, GlobalCapitalCallSlotQuery query) {
        return query.apply(store.list());
    }
}
