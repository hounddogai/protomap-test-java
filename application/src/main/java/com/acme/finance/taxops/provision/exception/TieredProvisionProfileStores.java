package com.acme.finance.taxops.provision.exception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredProvisionProfileStores {
    private TieredProvisionProfileStores() {}

    public static TieredProvisionProfileStore newMemoryTieredProvisionProfileStore() {
        return new MemoryTieredProvisionProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredProvisionProfileStore newCachedTieredProvisionProfileStore(TieredProvisionProfileStore inner, int ttl, Clock clock) {
        return new CachedTieredProvisionProfileStore(
                inner,
                Caches.<TieredProvisionProfile>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<TieredProvisionProfile> findTieredProvisionProfiles(TieredProvisionProfileStore store, TieredProvisionProfileQuery query) {
        return query.apply(store.list());
    }
}
