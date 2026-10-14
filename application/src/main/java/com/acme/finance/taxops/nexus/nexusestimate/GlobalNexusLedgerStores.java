package com.acme.finance.taxops.nexus.nexusestimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalNexusLedgerStores {
    private GlobalNexusLedgerStores() {}

    public static GlobalNexusLedgerStore newMemoryGlobalNexusLedgerStore() {
        return new MemoryGlobalNexusLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalNexusLedgerStore newCachedGlobalNexusLedgerStore(GlobalNexusLedgerStore inner, int ttl, Clock clock) {
        return new CachedGlobalNexusLedgerStore(inner, Caches.<GlobalNexusLedger>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<GlobalNexusLedger> findGlobalNexusLedgers(GlobalNexusLedgerStore store, GlobalNexusLedgerQuery query) {
        return query.apply(store.list());
    }
}
