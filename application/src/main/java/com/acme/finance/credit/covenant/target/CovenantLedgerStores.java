package com.acme.finance.credit.covenant.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CovenantLedgerStores {
    private CovenantLedgerStores() {}

    public static CovenantLedgerStore newMemoryCovenantLedgerStore() {
        return new MemoryCovenantLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static CovenantLedgerStore newCachedCovenantLedgerStore(CovenantLedgerStore inner, int ttl, Clock clock) {
        return new CachedCovenantLedgerStore(inner, Caches.<CovenantLedger>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<CovenantLedger> findCovenantLedgers(CovenantLedgerStore store, CovenantLedgerQuery query) {
        return query.apply(store.list());
    }
}
