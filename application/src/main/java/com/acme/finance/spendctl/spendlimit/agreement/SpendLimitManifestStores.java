package com.acme.finance.spendctl.spendlimit.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SpendLimitManifestStores {
    private SpendLimitManifestStores() {}

    public static SpendLimitManifestStore newMemorySpendLimitManifestStore() {
        return new MemorySpendLimitManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static SpendLimitManifestStore newCachedSpendLimitManifestStore(SpendLimitManifestStore inner, int ttl, Clock clock) {
        return new CachedSpendLimitManifestStore(inner, Caches.<SpendLimitManifest>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<SpendLimitManifest> findSpendLimitManifests(SpendLimitManifestStore store, SpendLimitManifestQuery query) {
        return query.apply(store.list());
    }
}
