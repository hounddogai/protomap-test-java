package com.acme.finance.credit.creditline.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalCreditLineSlotStores {
    private RegionalCreditLineSlotStores() {}

    public static RegionalCreditLineSlotStore newMemoryRegionalCreditLineSlotStore() {
        return new MemoryRegionalCreditLineSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalCreditLineSlotStore newCachedRegionalCreditLineSlotStore(RegionalCreditLineSlotStore inner, int ttl, Clock clock) {
        return new CachedRegionalCreditLineSlotStore(
                inner,
                Caches.<RegionalCreditLineSlot>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RegionalCreditLineSlot> findRegionalCreditLineSlots(RegionalCreditLineSlotStore store, RegionalCreditLineSlotQuery query) {
        return query.apply(store.list());
    }
}
