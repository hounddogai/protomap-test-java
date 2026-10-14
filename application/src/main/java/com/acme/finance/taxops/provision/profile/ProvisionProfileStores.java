package com.acme.finance.taxops.provision.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ProvisionProfileStores {
    private ProvisionProfileStores() {}

    public static ProvisionProfileStore newMemoryProvisionProfileStore() {
        return new MemoryProvisionProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static ProvisionProfileStore newCachedProvisionProfileStore(ProvisionProfileStore inner, int ttl, Clock clock) {
        return new CachedProvisionProfileStore(inner, Caches.<ProvisionProfile>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ProvisionProfile> findProvisionProfiles(ProvisionProfileStore store, ProvisionProfileQuery query) {
        return query.apply(store.list());
    }
}
