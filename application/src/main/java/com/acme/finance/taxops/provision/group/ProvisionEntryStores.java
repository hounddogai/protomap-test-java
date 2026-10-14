package com.acme.finance.taxops.provision.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ProvisionEntryStores {
    private ProvisionEntryStores() {}

    public static ProvisionEntryStore newMemoryProvisionEntryStore() {
        return new MemoryProvisionEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static ProvisionEntryStore newCachedProvisionEntryStore(ProvisionEntryStore inner, int ttl, Clock clock) {
        return new CachedProvisionEntryStore(inner, Caches.<ProvisionEntry>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ProvisionEntry> findProvisionEntries(ProvisionEntryStore store, ProvisionEntryQuery query) {
        return query.apply(store.list());
    }
}
