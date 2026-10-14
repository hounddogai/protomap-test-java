package com.acme.finance.investor.capitalcall.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientCapitalCallLedgerStores {
    private LenientCapitalCallLedgerStores() {}

    public static LenientCapitalCallLedgerStore newMemoryLenientCapitalCallLedgerStore() {
        return new MemoryLenientCapitalCallLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientCapitalCallLedgerStore newCachedLenientCapitalCallLedgerStore(LenientCapitalCallLedgerStore inner, int ttl, Clock clock) {
        return new CachedLenientCapitalCallLedgerStore(
                inner,
                Caches.<LenientCapitalCallLedger>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<LenientCapitalCallLedger> findLenientCapitalCallLedgers(LenientCapitalCallLedgerStore store, LenientCapitalCallLedgerQuery query) {
        return query.apply(store.list());
    }
}
