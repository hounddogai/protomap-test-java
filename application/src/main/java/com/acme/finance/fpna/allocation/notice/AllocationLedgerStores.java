package com.acme.finance.fpna.allocation.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationLedgerStores {
    private AllocationLedgerStores() {}

    public static AllocationLedgerStore newMemoryAllocationLedgerStore() {
        return new MemoryAllocationLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationLedgerStore newCachedAllocationLedgerStore(AllocationLedgerStore inner, int ttl, Clock clock) {
        return new CachedAllocationLedgerStore(inner, Caches.<AllocationLedger>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<AllocationLedger> findAllocationLedgers(AllocationLedgerStore store, AllocationLedgerQuery query) {
        return query.apply(store.list());
    }
}
