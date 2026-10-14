package com.acme.finance.cashmgmt.cashposition.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CashPositionWindowStores {
    private CashPositionWindowStores() {}

    public static CashPositionWindowStore newMemoryCashPositionWindowStore() {
        return new MemoryCashPositionWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static CashPositionWindowStore newCachedCashPositionWindowStore(CashPositionWindowStore inner, int ttl, Clock clock) {
        return new CachedCashPositionWindowStore(inner, Caches.<CashPositionWindow>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<CashPositionWindow> findCashPositionWindows(CashPositionWindowStore store, CashPositionWindowQuery query) {
        return query.apply(store.list());
    }
}
