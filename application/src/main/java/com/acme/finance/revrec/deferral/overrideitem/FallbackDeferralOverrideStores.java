package com.acme.finance.revrec.deferral.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackDeferralOverrideStores {
    private FallbackDeferralOverrideStores() {}

    public static FallbackDeferralOverrideStore newMemoryFallbackDeferralOverrideStore() {
        return new MemoryFallbackDeferralOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackDeferralOverrideStore newCachedFallbackDeferralOverrideStore(FallbackDeferralOverrideStore inner, int ttl, Clock clock) {
        return new CachedFallbackDeferralOverrideStore(
                inner,
                Caches.<FallbackDeferralOverride>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<FallbackDeferralOverride> findFallbackDeferralOverrides(FallbackDeferralOverrideStore store, FallbackDeferralOverrideQuery query) {
        return query.apply(store.list());
    }
}
