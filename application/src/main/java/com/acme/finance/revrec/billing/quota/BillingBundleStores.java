package com.acme.finance.revrec.billing.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BillingBundleStores {
    private BillingBundleStores() {}

    public static BillingBundleStore newMemoryBillingBundleStore() {
        return new MemoryBillingBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static BillingBundleStore newCachedBillingBundleStore(BillingBundleStore inner, int ttl, Clock clock) {
        return new CachedBillingBundleStore(inner, Caches.<BillingBundle>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<BillingBundle> findBillingBundles(BillingBundleStore store, BillingBundleQuery query) {
        return query.apply(store.list());
    }
}
