package com.acme.finance.taxops.provision.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ProvisionBundleStores {
    private ProvisionBundleStores() {}

    public static ProvisionBundleStore newMemoryProvisionBundleStore() {
        return new MemoryProvisionBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ProvisionBundleStore newCachedProvisionBundleStore(ProvisionBundleStore inner, int ttl, Clock clock) {
        return new CachedProvisionBundleStore(inner, Caches.<ProvisionBundle>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<ProvisionBundle> findProvisionBundles(ProvisionBundleStore store, ProvisionBundleQuery query) {
        return query.apply(store.list());
    }
}
