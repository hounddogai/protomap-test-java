package com.acme.finance.revrec.billing.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BillingOverrideStores {
    private BillingOverrideStores() {}

    public static BillingOverrideStore newMemoryBillingOverrideStore() {
        return new MemoryBillingOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static BillingOverrideStore newCachedBillingOverrideStore(BillingOverrideStore inner, int ttl, Clock clock) {
        return new CachedBillingOverrideStore(inner, Caches.<BillingOverride>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<BillingOverride> findBillingOverrides(BillingOverrideStore store, BillingOverrideQuery query) {
        return query.apply(store.list());
    }
}
