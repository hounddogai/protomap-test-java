package com.acme.finance.revrec.billing.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BillingTierStores {
    private BillingTierStores() {}

    public static BillingTierStore newMemoryBillingTierStore() {
        return new MemoryBillingTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static BillingTierStore newCachedBillingTierStore(BillingTierStore inner, int ttl, Clock clock) {
        return new CachedBillingTierStore(inner, Caches.<BillingTier>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<BillingTier> findBillingTiers(BillingTierStore store, BillingTierQuery query) {
        return query.apply(store.list());
    }
}
