package com.acme.finance.taxops.taxreturn.returngroup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedTaxReturnSlotStores {
    private CappedTaxReturnSlotStores() {}

    public static CappedTaxReturnSlotStore newMemoryCappedTaxReturnSlotStore() {
        return new MemoryCappedTaxReturnSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedTaxReturnSlotStore newCachedCappedTaxReturnSlotStore(CappedTaxReturnSlotStore inner, int ttl, Clock clock) {
        return new CachedCappedTaxReturnSlotStore(
                inner,
                Caches.<CappedTaxReturnSlot>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<CappedTaxReturnSlot> findCappedTaxReturnSlots(CappedTaxReturnSlotStore store, CappedTaxReturnSlotQuery query) {
        return query.apply(store.list());
    }
}
