package com.acme.finance.fpna.allocation.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultAllocationLedgerStores {
    private DefaultAllocationLedgerStores() {}

    public static DefaultAllocationLedgerStore newMemoryDefaultAllocationLedgerStore() {
        return new MemoryDefaultAllocationLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultAllocationLedgerStore newCachedDefaultAllocationLedgerStore(DefaultAllocationLedgerStore inner, int ttl, Clock clock) {
        return new CachedDefaultAllocationLedgerStore(
                inner,
                Caches.<DefaultAllocationLedger>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<DefaultAllocationLedger> findDefaultAllocationLedgers(DefaultAllocationLedgerStore store, DefaultAllocationLedgerQuery query) {
        return query.apply(store.list());
    }
}
