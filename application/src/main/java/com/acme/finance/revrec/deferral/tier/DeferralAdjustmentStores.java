package com.acme.finance.revrec.deferral.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DeferralAdjustmentStores {
    private DeferralAdjustmentStores() {}

    public static DeferralAdjustmentStore newMemoryDeferralAdjustmentStore() {
        return new MemoryDeferralAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static DeferralAdjustmentStore newCachedDeferralAdjustmentStore(DeferralAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedDeferralAdjustmentStore(inner, Caches.<DeferralAdjustment>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<DeferralAdjustment> findDeferralAdjustments(DeferralAdjustmentStore store, DeferralAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
