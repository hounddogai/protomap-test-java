package com.acme.finance.investor.allocation.item;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationItemStores {
    private AllocationItemStores() {}

    public static AllocationItemStore newMemoryAllocationItemStore() {
        return new MemoryAllocationItemStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationItemStore newCachedAllocationItemStore(AllocationItemStore inner, int ttl, Clock clock) {
        return new CachedAllocationItemStore(inner, Caches.<AllocationItem>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<AllocationItem> findAllocationItems(AllocationItemStore store, AllocationItemQuery query) {
        return query.apply(store.list());
    }
}
