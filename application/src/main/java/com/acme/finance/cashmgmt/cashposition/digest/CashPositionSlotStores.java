package com.acme.finance.cashmgmt.cashposition.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CashPositionSlotStores {
    private CashPositionSlotStores() {}

    public static CashPositionSlotStore newMemoryCashPositionSlotStore() {
        return new MemoryCashPositionSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static CashPositionSlotStore newCachedCashPositionSlotStore(CashPositionSlotStore inner, int ttl, Clock clock) {
        return new CachedCashPositionSlotStore(inner, Caches.<CashPositionSlot>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<CashPositionSlot> findCashPositionSlots(CashPositionSlotStore store, CashPositionSlotQuery query) {
        return query.apply(store.list());
    }
}
