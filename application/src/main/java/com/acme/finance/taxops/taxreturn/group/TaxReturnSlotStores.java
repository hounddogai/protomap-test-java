package com.acme.finance.taxops.taxreturn.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxReturnSlotStores {
    private TaxReturnSlotStores() {}

    public static TaxReturnSlotStore newMemoryTaxReturnSlotStore() {
        return new MemoryTaxReturnSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxReturnSlotStore newCachedTaxReturnSlotStore(TaxReturnSlotStore inner, int ttl, Clock clock) {
        return new CachedTaxReturnSlotStore(inner, Caches.<TaxReturnSlot>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<TaxReturnSlot> findTaxReturnSlots(TaxReturnSlotStore store, TaxReturnSlotQuery query) {
        return query.apply(store.list());
    }
}
