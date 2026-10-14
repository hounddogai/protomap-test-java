package com.acme.finance.spendctl.spendlimit.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackSpendLimitBundleStores {
    private FallbackSpendLimitBundleStores() {}

    public static FallbackSpendLimitBundleStore newMemoryFallbackSpendLimitBundleStore() {
        return new MemoryFallbackSpendLimitBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackSpendLimitBundleStore newCachedFallbackSpendLimitBundleStore(FallbackSpendLimitBundleStore inner, int ttl, Clock clock) {
        return new CachedFallbackSpendLimitBundleStore(
                inner,
                Caches.<FallbackSpendLimitBundle>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<FallbackSpendLimitBundle> findFallbackSpendLimitBundles(FallbackSpendLimitBundleStore store, FallbackSpendLimitBundleQuery query) {
        return query.apply(store.list());
    }
}
