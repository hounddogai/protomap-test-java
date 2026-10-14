package com.acme.finance.credit.creditline.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledCreditLineManifestStores {
    private ScheduledCreditLineManifestStores() {}

    public static ScheduledCreditLineManifestStore newMemoryScheduledCreditLineManifestStore() {
        return new MemoryScheduledCreditLineManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledCreditLineManifestStore newCachedScheduledCreditLineManifestStore(ScheduledCreditLineManifestStore inner, int ttl, Clock clock) {
        return new CachedScheduledCreditLineManifestStore(
                inner,
                Caches.<ScheduledCreditLineManifest>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledCreditLineManifest> findScheduledCreditLineManifests(ScheduledCreditLineManifestStore store, ScheduledCreditLineManifestQuery query) {
        return query.apply(store.list());
    }
}
