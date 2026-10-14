package com.acme.finance.revrec.billing.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BillingProfileStores {
    private BillingProfileStores() {}

    public static BillingProfileStore newMemoryBillingProfileStore() {
        return new MemoryBillingProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static BillingProfileStore newCachedBillingProfileStore(BillingProfileStore inner, int ttl, Clock clock) {
        return new CachedBillingProfileStore(inner, Caches.<BillingProfile>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<BillingProfile> findBillingProfiles(BillingProfileStore store, BillingProfileQuery query) {
        return query.apply(store.list());
    }
}
