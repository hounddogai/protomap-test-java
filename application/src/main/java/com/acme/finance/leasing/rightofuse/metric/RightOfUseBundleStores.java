package com.acme.finance.leasing.rightofuse.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RightOfUseBundleStores {
    private RightOfUseBundleStores() {}

    public static RightOfUseBundleStore newMemoryRightOfUseBundleStore() {
        return new MemoryRightOfUseBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static RightOfUseBundleStore newCachedRightOfUseBundleStore(RightOfUseBundleStore inner, int ttl, Clock clock) {
        return new CachedRightOfUseBundleStore(inner, Caches.<RightOfUseBundle>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<RightOfUseBundle> findRightOfUseBundles(RightOfUseBundleStore store, RightOfUseBundleQuery query) {
        return query.apply(store.list());
    }
}
