package com.acme.finance.closeops.accrual.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AccrualBundleStores {
    private AccrualBundleStores() {}

    public static AccrualBundleStore newMemoryAccrualBundleStore() {
        return new MemoryAccrualBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static AccrualBundleStore newCachedAccrualBundleStore(AccrualBundleStore inner, int ttl, Clock clock) {
        return new CachedAccrualBundleStore(inner, Caches.<AccrualBundle>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<AccrualBundle> findAccrualBundles(AccrualBundleStore store, AccrualBundleQuery query) {
        return query.apply(store.list());
    }
}
