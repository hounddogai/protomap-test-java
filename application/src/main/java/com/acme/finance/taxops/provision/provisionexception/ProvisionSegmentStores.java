package com.acme.finance.taxops.provision.provisionexception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ProvisionSegmentStores {
    private ProvisionSegmentStores() {}

    public static ProvisionSegmentStore newMemoryProvisionSegmentStore() {
        return new MemoryProvisionSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static ProvisionSegmentStore newCachedProvisionSegmentStore(ProvisionSegmentStore inner, int ttl, Clock clock) {
        return new CachedProvisionSegmentStore(inner, Caches.<ProvisionSegment>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ProvisionSegment> findProvisionSegments(ProvisionSegmentStore store, ProvisionSegmentQuery query) {
        return query.apply(store.list());
    }
}
