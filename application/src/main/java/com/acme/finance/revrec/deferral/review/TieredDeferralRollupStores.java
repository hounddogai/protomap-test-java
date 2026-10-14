package com.acme.finance.revrec.deferral.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredDeferralRollupStores {
    private TieredDeferralRollupStores() {}

    public static TieredDeferralRollupStore newMemoryTieredDeferralRollupStore() {
        return new MemoryTieredDeferralRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredDeferralRollupStore newCachedTieredDeferralRollupStore(TieredDeferralRollupStore inner, int ttl, Clock clock) {
        return new CachedTieredDeferralRollupStore(
                inner,
                Caches.<TieredDeferralRollup>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<TieredDeferralRollup> findTieredDeferralRollups(TieredDeferralRollupStore store, TieredDeferralRollupQuery query) {
        return query.apply(store.list());
    }
}
