package com.acme.finance.investor.allocation.allocationitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedAllocationItemStores {
    private WeightedAllocationItemStores() {}

    public static WeightedAllocationItemStore newMemoryWeightedAllocationItemStore() {
        return new MemoryWeightedAllocationItemStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedAllocationItemStore newCachedWeightedAllocationItemStore(WeightedAllocationItemStore inner, int ttl, Clock clock) {
        return new CachedWeightedAllocationItemStore(
                inner,
                Caches.<WeightedAllocationItem>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<WeightedAllocationItem> findWeightedAllocationItems(WeightedAllocationItemStore store, WeightedAllocationItemQuery query) {
        return query.apply(store.list());
    }
}
