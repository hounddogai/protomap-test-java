package com.acme.finance.regreport.statutoryreturn.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultStatutoryReturnSlotStores {
    private DefaultStatutoryReturnSlotStores() {}

    public static DefaultStatutoryReturnSlotStore newMemoryDefaultStatutoryReturnSlotStore() {
        return new MemoryDefaultStatutoryReturnSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultStatutoryReturnSlotStore newCachedDefaultStatutoryReturnSlotStore(DefaultStatutoryReturnSlotStore inner, int ttl, Clock clock) {
        return new CachedDefaultStatutoryReturnSlotStore(
                inner,
                Caches.<DefaultStatutoryReturnSlot>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<DefaultStatutoryReturnSlot> findDefaultStatutoryReturnSlots(DefaultStatutoryReturnSlotStore store, DefaultStatutoryReturnSlotQuery query) {
        return query.apply(store.list());
    }
}
