package com.acme.finance.regreport.statutoryreturn.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StatutoryReturnSlotStores {
    private StatutoryReturnSlotStores() {}

    public static StatutoryReturnSlotStore newMemoryStatutoryReturnSlotStore() {
        return new MemoryStatutoryReturnSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static StatutoryReturnSlotStore newCachedStatutoryReturnSlotStore(StatutoryReturnSlotStore inner, int ttl, Clock clock) {
        return new CachedStatutoryReturnSlotStore(
                inner,
                Caches.<StatutoryReturnSlot>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<StatutoryReturnSlot> findStatutoryReturnSlots(StatutoryReturnSlotStore store, StatutoryReturnSlotQuery query) {
        return query.apply(store.list());
    }
}
