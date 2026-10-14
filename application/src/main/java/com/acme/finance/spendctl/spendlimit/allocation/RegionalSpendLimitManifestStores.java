package com.acme.finance.spendctl.spendlimit.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalSpendLimitManifestStores {
    private RegionalSpendLimitManifestStores() {}

    public static RegionalSpendLimitManifestStore newMemoryRegionalSpendLimitManifestStore() {
        return new MemoryRegionalSpendLimitManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalSpendLimitManifestStore newCachedRegionalSpendLimitManifestStore(RegionalSpendLimitManifestStore inner, int ttl, Clock clock) {
        return new CachedRegionalSpendLimitManifestStore(
                inner,
                Caches.<RegionalSpendLimitManifest>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<RegionalSpendLimitManifest> findRegionalSpendLimitManifests(RegionalSpendLimitManifestStore store, RegionalSpendLimitManifestQuery query) {
        return query.apply(store.list());
    }
}
