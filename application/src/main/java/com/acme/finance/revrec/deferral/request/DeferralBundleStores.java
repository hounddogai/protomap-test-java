package com.acme.finance.revrec.deferral.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DeferralBundleStores {
    private DeferralBundleStores() {}

    public static DeferralBundleStore newMemoryDeferralBundleStore() {
        return new MemoryDeferralBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static DeferralBundleStore newCachedDeferralBundleStore(DeferralBundleStore inner, int ttl, Clock clock) {
        return new CachedDeferralBundleStore(inner, Caches.<DeferralBundle>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<DeferralBundle> findDeferralBundles(DeferralBundleStore store, DeferralBundleQuery query) {
        return query.apply(store.list());
    }
}
