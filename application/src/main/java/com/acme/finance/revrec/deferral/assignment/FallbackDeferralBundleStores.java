package com.acme.finance.revrec.deferral.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackDeferralBundleStores {
    private FallbackDeferralBundleStores() {}

    public static FallbackDeferralBundleStore newMemoryFallbackDeferralBundleStore() {
        return new MemoryFallbackDeferralBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackDeferralBundleStore newCachedFallbackDeferralBundleStore(FallbackDeferralBundleStore inner, int ttl, Clock clock) {
        return new CachedFallbackDeferralBundleStore(
                inner,
                Caches.<FallbackDeferralBundle>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<FallbackDeferralBundle> findFallbackDeferralBundles(FallbackDeferralBundleStore store, FallbackDeferralBundleQuery query) {
        return query.apply(store.list());
    }
}
