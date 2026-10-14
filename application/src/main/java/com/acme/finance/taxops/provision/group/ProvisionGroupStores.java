package com.acme.finance.taxops.provision.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ProvisionGroupStores {
    private ProvisionGroupStores() {}

    public static ProvisionGroupStore newMemoryProvisionGroupStore() {
        return new MemoryProvisionGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static ProvisionGroupStore newCachedProvisionGroupStore(ProvisionGroupStore inner, int ttl, Clock clock) {
        return new CachedProvisionGroupStore(inner, Caches.<ProvisionGroup>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<ProvisionGroup> findProvisionGroups(ProvisionGroupStore store, ProvisionGroupQuery query) {
        return query.apply(store.list());
    }
}
