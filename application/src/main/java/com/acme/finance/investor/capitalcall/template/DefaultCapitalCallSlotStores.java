package com.acme.finance.investor.capitalcall.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultCapitalCallSlotStores {
    private DefaultCapitalCallSlotStores() {}

    public static DefaultCapitalCallSlotStore newMemoryDefaultCapitalCallSlotStore() {
        return new MemoryDefaultCapitalCallSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultCapitalCallSlotStore newCachedDefaultCapitalCallSlotStore(DefaultCapitalCallSlotStore inner, int ttl, Clock clock) {
        return new CachedDefaultCapitalCallSlotStore(
                inner,
                Caches.<DefaultCapitalCallSlot>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<DefaultCapitalCallSlot> findDefaultCapitalCallSlots(DefaultCapitalCallSlotStore store, DefaultCapitalCallSlotQuery query) {
        return query.apply(store.list());
    }
}
