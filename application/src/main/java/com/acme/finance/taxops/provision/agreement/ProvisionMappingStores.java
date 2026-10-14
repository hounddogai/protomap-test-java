package com.acme.finance.taxops.provision.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ProvisionMappingStores {
    private ProvisionMappingStores() {}

    public static ProvisionMappingStore newMemoryProvisionMappingStore() {
        return new MemoryProvisionMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static ProvisionMappingStore newCachedProvisionMappingStore(ProvisionMappingStore inner, int ttl, Clock clock) {
        return new CachedProvisionMappingStore(inner, Caches.<ProvisionMapping>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ProvisionMapping> findProvisionMappings(ProvisionMappingStore store, ProvisionMappingQuery query) {
        return query.apply(store.list());
    }
}
