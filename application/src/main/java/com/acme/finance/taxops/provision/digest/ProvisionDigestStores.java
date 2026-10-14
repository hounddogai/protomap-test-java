package com.acme.finance.taxops.provision.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ProvisionDigestStores {
    private ProvisionDigestStores() {}

    public static ProvisionDigestStore newMemoryProvisionDigestStore() {
        return new MemoryProvisionDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static ProvisionDigestStore newCachedProvisionDigestStore(ProvisionDigestStore inner, int ttl, Clock clock) {
        return new CachedProvisionDigestStore(inner, Caches.<ProvisionDigest>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ProvisionDigest> findProvisionDigests(ProvisionDigestStore store, ProvisionDigestQuery query) {
        return query.apply(store.list());
    }
}
