package com.acme.finance.investor.capitalcall.callestimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CapitalCallLedgerStores {
    private CapitalCallLedgerStores() {}

    public static CapitalCallLedgerStore newMemoryCapitalCallLedgerStore() {
        return new MemoryCapitalCallLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static CapitalCallLedgerStore newCachedCapitalCallLedgerStore(CapitalCallLedgerStore inner, int ttl, Clock clock) {
        return new CachedCapitalCallLedgerStore(inner, Caches.<CapitalCallLedger>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<CapitalCallLedger> findCapitalCallLedgers(CapitalCallLedgerStore store, CapitalCallLedgerQuery query) {
        return query.apply(store.list());
    }
}
