package com.acme.finance.revrec.deferral.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackDeferralRollupStores {
    private FallbackDeferralRollupStores() {}

    public static FallbackDeferralRollupStore newMemoryFallbackDeferralRollupStore() {
        return new MemoryFallbackDeferralRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackDeferralRollupStore newCachedFallbackDeferralRollupStore(FallbackDeferralRollupStore inner, int ttl, Clock clock) {
        return new CachedFallbackDeferralRollupStore(
                inner,
                Caches.<FallbackDeferralRollup>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<FallbackDeferralRollup> findFallbackDeferralRollups(FallbackDeferralRollupStore store, FallbackDeferralRollupQuery query) {
        return query.apply(store.list());
    }
}
