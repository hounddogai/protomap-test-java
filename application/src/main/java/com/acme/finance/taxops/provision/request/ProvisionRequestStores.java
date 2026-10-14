package com.acme.finance.taxops.provision.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ProvisionRequestStores {
    private ProvisionRequestStores() {}

    public static ProvisionRequestStore newMemoryProvisionRequestStore() {
        return new MemoryProvisionRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static ProvisionRequestStore newCachedProvisionRequestStore(ProvisionRequestStore inner, int ttl, Clock clock) {
        return new CachedProvisionRequestStore(inner, Caches.<ProvisionRequest>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ProvisionRequest> findProvisionRequests(ProvisionRequestStore store, ProvisionRequestQuery query) {
        return query.apply(store.list());
    }
}
