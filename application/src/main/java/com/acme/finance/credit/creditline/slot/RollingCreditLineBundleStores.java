package com.acme.finance.credit.creditline.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingCreditLineBundleStores {
    private RollingCreditLineBundleStores() {}

    public static RollingCreditLineBundleStore newMemoryRollingCreditLineBundleStore() {
        return new MemoryRollingCreditLineBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingCreditLineBundleStore newCachedRollingCreditLineBundleStore(RollingCreditLineBundleStore inner, int ttl, Clock clock) {
        return new CachedRollingCreditLineBundleStore(
                inner,
                Caches.<RollingCreditLineBundle>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RollingCreditLineBundle> findRollingCreditLineBundles(RollingCreditLineBundleStore store, RollingCreditLineBundleQuery query) {
        return query.apply(store.list());
    }
}
