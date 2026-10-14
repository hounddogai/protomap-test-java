package com.acme.finance.revrec.deferral.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DeferralWindowStores {
    private DeferralWindowStores() {}

    public static DeferralWindowStore newMemoryDeferralWindowStore() {
        return new MemoryDeferralWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static DeferralWindowStore newCachedDeferralWindowStore(DeferralWindowStore inner, int ttl, Clock clock) {
        return new CachedDeferralWindowStore(inner, Caches.<DeferralWindow>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<DeferralWindow> findDeferralWindows(DeferralWindowStore store, DeferralWindowQuery query) {
        return query.apply(store.list());
    }
}
