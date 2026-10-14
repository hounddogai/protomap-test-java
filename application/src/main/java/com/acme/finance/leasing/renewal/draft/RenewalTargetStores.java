package com.acme.finance.leasing.renewal.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RenewalTargetStores {
    private RenewalTargetStores() {}

    public static RenewalTargetStore newMemoryRenewalTargetStore() {
        return new MemoryRenewalTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static RenewalTargetStore newCachedRenewalTargetStore(RenewalTargetStore inner, int ttl, Clock clock) {
        return new CachedRenewalTargetStore(inner, Caches.<RenewalTarget>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<RenewalTarget> findRenewalTargets(RenewalTargetStore store, RenewalTargetQuery query) {
        return query.apply(store.list());
    }
}
