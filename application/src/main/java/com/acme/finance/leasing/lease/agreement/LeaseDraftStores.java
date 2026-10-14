package com.acme.finance.leasing.lease.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LeaseDraftStores {
    private LeaseDraftStores() {}

    public static LeaseDraftStore newMemoryLeaseDraftStore() {
        return new MemoryLeaseDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static LeaseDraftStore newCachedLeaseDraftStore(LeaseDraftStore inner, int ttl, Clock clock) {
        return new CachedLeaseDraftStore(inner, Caches.<LeaseDraft>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<LeaseDraft> findLeaseDrafts(LeaseDraftStore store, LeaseDraftQuery query) {
        return query.apply(store.list());
    }
}
