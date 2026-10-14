package com.acme.finance.closeops.consolidation.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ConsolidationProfileStores {
    private ConsolidationProfileStores() {}

    public static ConsolidationProfileStore newMemoryConsolidationProfileStore() {
        return new MemoryConsolidationProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static ConsolidationProfileStore newCachedConsolidationProfileStore(ConsolidationProfileStore inner, int ttl, Clock clock) {
        return new CachedConsolidationProfileStore(
                inner,
                Caches.<ConsolidationProfile>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ConsolidationProfile> findConsolidationProfiles(ConsolidationProfileStore store, ConsolidationProfileQuery query) {
        return query.apply(store.list());
    }
}
