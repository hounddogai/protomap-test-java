package com.acme.finance.taxops.provision.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ProvisionOverrideStores {
    private ProvisionOverrideStores() {}

    public static ProvisionOverrideStore newMemoryProvisionOverrideStore() {
        return new MemoryProvisionOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static ProvisionOverrideStore newCachedProvisionOverrideStore(ProvisionOverrideStore inner, int ttl, Clock clock) {
        return new CachedProvisionOverrideStore(inner, Caches.<ProvisionOverride>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ProvisionOverride> findProvisionOverrides(ProvisionOverrideStore store, ProvisionOverrideQuery query) {
        return query.apply(store.list());
    }
}
