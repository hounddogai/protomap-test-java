package com.acme.finance.taxops.provision.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ProvisionWindowStores {
    private ProvisionWindowStores() {}

    public static ProvisionWindowStore newMemoryProvisionWindowStore() {
        return new MemoryProvisionWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static ProvisionWindowStore newCachedProvisionWindowStore(ProvisionWindowStore inner, int ttl, Clock clock) {
        return new CachedProvisionWindowStore(inner, Caches.<ProvisionWindow>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ProvisionWindow> findProvisionWindows(ProvisionWindowStore store, ProvisionWindowQuery query) {
        return query.apply(store.list());
    }
}
