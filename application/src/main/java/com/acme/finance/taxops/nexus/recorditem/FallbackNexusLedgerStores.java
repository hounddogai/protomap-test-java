package com.acme.finance.taxops.nexus.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackNexusLedgerStores {
    private FallbackNexusLedgerStores() {}

    public static FallbackNexusLedgerStore newMemoryFallbackNexusLedgerStore() {
        return new MemoryFallbackNexusLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackNexusLedgerStore newCachedFallbackNexusLedgerStore(FallbackNexusLedgerStore inner, int ttl, Clock clock) {
        return new CachedFallbackNexusLedgerStore(
                inner,
                Caches.<FallbackNexusLedger>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<FallbackNexusLedger> findFallbackNexusLedgers(FallbackNexusLedgerStore store, FallbackNexusLedgerQuery query) {
        return query.apply(store.list());
    }
}
