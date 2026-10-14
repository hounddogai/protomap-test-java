package com.acme.finance.spendctl.purchasecard.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledPurchaseCardBundleStores {
    private ScheduledPurchaseCardBundleStores() {}

    public static ScheduledPurchaseCardBundleStore newMemoryScheduledPurchaseCardBundleStore() {
        return new MemoryScheduledPurchaseCardBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledPurchaseCardBundleStore newCachedScheduledPurchaseCardBundleStore(ScheduledPurchaseCardBundleStore inner, int ttl, Clock clock) {
        return new CachedScheduledPurchaseCardBundleStore(
                inner,
                Caches.<ScheduledPurchaseCardBundle>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledPurchaseCardBundle> findScheduledPurchaseCardBundles(ScheduledPurchaseCardBundleStore store, ScheduledPurchaseCardBundleQuery query) {
        return query.apply(store.list());
    }
}
