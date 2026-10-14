package com.acme.finance.investor.nav.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NavLedgerStores {
    private NavLedgerStores() {}

    public static NavLedgerStore newMemoryNavLedgerStore() {
        return new MemoryNavLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static NavLedgerStore newCachedNavLedgerStore(NavLedgerStore inner, int ttl, Clock clock) {
        return new CachedNavLedgerStore(inner, Caches.<NavLedger>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<NavLedger> findNavLedgers(NavLedgerStore store, NavLedgerQuery query) {
        return query.apply(store.list());
    }
}
