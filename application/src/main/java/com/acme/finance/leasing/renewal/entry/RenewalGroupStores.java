package com.acme.finance.leasing.renewal.entry;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RenewalGroupStores {
    private RenewalGroupStores() {}

    public static RenewalGroupStore newMemoryRenewalGroupStore() {
        return new MemoryRenewalGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static RenewalGroupStore newCachedRenewalGroupStore(RenewalGroupStore inner, int ttl, Clock clock) {
        return new CachedRenewalGroupStore(inner, Caches.<RenewalGroup>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<RenewalGroup> findRenewalGroups(RenewalGroupStore store, RenewalGroupQuery query) {
        return query.apply(store.list());
    }
}
