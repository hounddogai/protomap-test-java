package com.acme.finance.taxops.provision.provisionexception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryProvisionSegmentStores {
    private PrimaryProvisionSegmentStores() {}

    public static PrimaryProvisionSegmentStore newMemoryPrimaryProvisionSegmentStore() {
        return new MemoryPrimaryProvisionSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryProvisionSegmentStore newCachedPrimaryProvisionSegmentStore(PrimaryProvisionSegmentStore inner, int ttl, Clock clock) {
        return new CachedPrimaryProvisionSegmentStore(
                inner,
                Caches.<PrimaryProvisionSegment>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryProvisionSegment> findPrimaryProvisionSegments(PrimaryProvisionSegmentStore store, PrimaryProvisionSegmentQuery query) {
        return query.apply(store.list());
    }
}
