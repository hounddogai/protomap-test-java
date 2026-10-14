package com.acme.finance.spendctl.spendlimit.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SpendLimitBundleStores {
    private SpendLimitBundleStores() {}

    public static SpendLimitBundleStore newMemorySpendLimitBundleStore() {
        return new MemorySpendLimitBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static SpendLimitBundleStore newCachedSpendLimitBundleStore(SpendLimitBundleStore inner, int ttl, Clock clock) {
        return new CachedSpendLimitBundleStore(inner, Caches.<SpendLimitBundle>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<SpendLimitBundle> findSpendLimitBundles(SpendLimitBundleStore store, SpendLimitBundleQuery query) {
        return query.apply(store.list());
    }
}
