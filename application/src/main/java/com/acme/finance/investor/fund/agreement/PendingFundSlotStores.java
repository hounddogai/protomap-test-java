package com.acme.finance.investor.fund.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingFundSlotStores {
    private PendingFundSlotStores() {}

    public static PendingFundSlotStore newMemoryPendingFundSlotStore() {
        return new MemoryPendingFundSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingFundSlotStore newCachedPendingFundSlotStore(PendingFundSlotStore inner, int ttl, Clock clock) {
        return new CachedPendingFundSlotStore(inner, Caches.<PendingFundSlot>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<PendingFundSlot> findPendingFundSlots(PendingFundSlotStore store, PendingFundSlotQuery query) {
        return query.apply(store.list());
    }
}
