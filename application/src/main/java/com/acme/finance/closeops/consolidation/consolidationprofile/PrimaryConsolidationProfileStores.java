package com.acme.finance.closeops.consolidation.consolidationprofile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryConsolidationProfileStores {
    private PrimaryConsolidationProfileStores() {}

    public static PrimaryConsolidationProfileStore newMemoryPrimaryConsolidationProfileStore() {
        return new MemoryPrimaryConsolidationProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryConsolidationProfileStore newCachedPrimaryConsolidationProfileStore(PrimaryConsolidationProfileStore inner, int ttl, Clock clock) {
        return new CachedPrimaryConsolidationProfileStore(
                inner,
                Caches.<PrimaryConsolidationProfile>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryConsolidationProfile> findPrimaryConsolidationProfiles(PrimaryConsolidationProfileStore store, PrimaryConsolidationProfileQuery query) {
        return query.apply(store.list());
    }
}
