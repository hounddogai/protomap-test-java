package com.acme.finance.investor.fund.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalFundSlotStores {
    private GlobalFundSlotStores() {}

    public static GlobalFundSlotStore newMemoryGlobalFundSlotStore() {
        return new MemoryGlobalFundSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalFundSlotStore newCachedGlobalFundSlotStore(GlobalFundSlotStore inner, int ttl, Clock clock) {
        return new CachedGlobalFundSlotStore(inner, Caches.<GlobalFundSlot>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<GlobalFundSlot> findGlobalFundSlots(GlobalFundSlotStore store, GlobalFundSlotQuery query) {
        return query.apply(store.list());
    }
}
