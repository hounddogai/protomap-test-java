package com.acme.finance.investor.allocation.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalAllocationItemStores {
    private RegionalAllocationItemStores() {}

    public static RegionalAllocationItemStore newMemoryRegionalAllocationItemStore() {
        return new MemoryRegionalAllocationItemStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalAllocationItemStore newCachedRegionalAllocationItemStore(RegionalAllocationItemStore inner, int ttl, Clock clock) {
        return new CachedRegionalAllocationItemStore(
                inner,
                Caches.<RegionalAllocationItem>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<RegionalAllocationItem> findRegionalAllocationItems(RegionalAllocationItemStore store, RegionalAllocationItemQuery query) {
        return query.apply(store.list());
    }
}
