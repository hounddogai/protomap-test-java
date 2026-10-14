package com.acme.finance.revrec.billing.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BillingWindowStores {
    private BillingWindowStores() {}

    public static BillingWindowStore newMemoryBillingWindowStore() {
        return new MemoryBillingWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static BillingWindowStore newCachedBillingWindowStore(BillingWindowStore inner, int ttl, Clock clock) {
        return new CachedBillingWindowStore(inner, Caches.<BillingWindow>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<BillingWindow> findBillingWindows(BillingWindowStore store, BillingWindowQuery query) {
        return query.apply(store.list());
    }
}
