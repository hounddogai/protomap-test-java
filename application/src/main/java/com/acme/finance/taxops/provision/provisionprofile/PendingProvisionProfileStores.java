package com.acme.finance.taxops.provision.provisionprofile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingProvisionProfileStores {
    private PendingProvisionProfileStores() {}

    public static PendingProvisionProfileStore newMemoryPendingProvisionProfileStore() {
        return new MemoryPendingProvisionProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingProvisionProfileStore newCachedPendingProvisionProfileStore(PendingProvisionProfileStore inner, int ttl, Clock clock) {
        return new CachedPendingProvisionProfileStore(
                inner,
                Caches.<PendingProvisionProfile>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PendingProvisionProfile> findPendingProvisionProfiles(PendingProvisionProfileStore store, PendingProvisionProfileQuery query) {
        return query.apply(store.list());
    }
}
