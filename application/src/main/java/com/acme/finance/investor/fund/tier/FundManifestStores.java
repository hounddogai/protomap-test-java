package com.acme.finance.investor.fund.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FundManifestStores {
    private FundManifestStores() {}

    public static FundManifestStore newMemoryFundManifestStore() {
        return new MemoryFundManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static FundManifestStore newCachedFundManifestStore(FundManifestStore inner, int ttl, Clock clock) {
        return new CachedFundManifestStore(inner, Caches.<FundManifest>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<FundManifest> findFundManifests(FundManifestStore store, FundManifestQuery query) {
        return query.apply(store.list());
    }
}
