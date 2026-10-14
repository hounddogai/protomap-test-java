package com.acme.finance.leasing.rightofuse.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyRightOfUseDraftStores {
    private LegacyRightOfUseDraftStores() {}

    public static LegacyRightOfUseDraftStore newMemoryLegacyRightOfUseDraftStore() {
        return new MemoryLegacyRightOfUseDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyRightOfUseDraftStore newCachedLegacyRightOfUseDraftStore(LegacyRightOfUseDraftStore inner, int ttl, Clock clock) {
        return new CachedLegacyRightOfUseDraftStore(
                inner,
                Caches.<LegacyRightOfUseDraft>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<LegacyRightOfUseDraft> findLegacyRightOfUseDrafts(LegacyRightOfUseDraftStore store, LegacyRightOfUseDraftQuery query) {
        return query.apply(store.list());
    }
}
