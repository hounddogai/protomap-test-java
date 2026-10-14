package com.acme.finance.cashmgmt.cashposition.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CashPositionEntryStores {
    private CashPositionEntryStores() {}

    public static CashPositionEntryStore newMemoryCashPositionEntryStore() {
        return new MemoryCashPositionEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static CashPositionEntryStore newCachedCashPositionEntryStore(CashPositionEntryStore inner, int ttl, Clock clock) {
        return new CachedCashPositionEntryStore(inner, Caches.<CashPositionEntry>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<CashPositionEntry> findCashPositionEntries(CashPositionEntryStore store, CashPositionEntryQuery query) {
        return query.apply(store.list());
    }
}
