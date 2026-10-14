package com.acme.finance.regreport.statutoryreturn.entry;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingStatutoryReturnThresholdStores {
    private RollingStatutoryReturnThresholdStores() {}

    public static RollingStatutoryReturnThresholdStore newMemoryRollingStatutoryReturnThresholdStore() {
        return new MemoryRollingStatutoryReturnThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingStatutoryReturnThresholdStore newCachedRollingStatutoryReturnThresholdStore(RollingStatutoryReturnThresholdStore inner, int ttl, Clock clock) {
        return new CachedRollingStatutoryReturnThresholdStore(
                inner,
                Caches.<RollingStatutoryReturnThreshold>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<RollingStatutoryReturnThreshold> findRollingStatutoryReturnThresholds(RollingStatutoryReturnThresholdStore store, RollingStatutoryReturnThresholdQuery query) {
        return query.apply(store.list());
    }
}
