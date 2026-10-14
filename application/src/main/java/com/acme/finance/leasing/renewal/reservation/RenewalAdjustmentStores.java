package com.acme.finance.leasing.renewal.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RenewalAdjustmentStores {
    private RenewalAdjustmentStores() {}

    public static RenewalAdjustmentStore newMemoryRenewalAdjustmentStore() {
        return new MemoryRenewalAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static RenewalAdjustmentStore newCachedRenewalAdjustmentStore(RenewalAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedRenewalAdjustmentStore(inner, Caches.<RenewalAdjustment>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<RenewalAdjustment> findRenewalAdjustments(RenewalAdjustmentStore store, RenewalAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
