package com.acme.finance.investor.fund.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FundSlotStores {
    private FundSlotStores() {}

    public static FundSlotStore newMemoryFundSlotStore() {
        return new MemoryFundSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static FundSlotStore newCachedFundSlotStore(FundSlotStore inner, int ttl, Clock clock) {
        return new CachedFundSlotStore(inner, Caches.<FundSlot>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<FundSlot> findFundSlots(FundSlotStore store, FundSlotQuery query) {
        return query.apply(store.list());
    }
}
