package com.acme.finance.revrec.deferral.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DeferralRollupStores {
    private DeferralRollupStores() {}

    public static DeferralRollupStore newMemoryDeferralRollupStore() {
        return new MemoryDeferralRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static DeferralRollupStore newCachedDeferralRollupStore(DeferralRollupStore inner, int ttl, Clock clock) {
        return new CachedDeferralRollupStore(inner, Caches.<DeferralRollup>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<DeferralRollup> findDeferralRollups(DeferralRollupStore store, DeferralRollupQuery query) {
        return query.apply(store.list());
    }
}
