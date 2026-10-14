package com.acme.finance.spendctl.receipt.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalReceiptPlanStores {
    private SeasonalReceiptPlanStores() {}

    public static SeasonalReceiptPlanStore newMemorySeasonalReceiptPlanStore() {
        return new MemorySeasonalReceiptPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalReceiptPlanStore newCachedSeasonalReceiptPlanStore(SeasonalReceiptPlanStore inner, int ttl, Clock clock) {
        return new CachedSeasonalReceiptPlanStore(
                inner,
                Caches.<SeasonalReceiptPlan>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalReceiptPlan> findSeasonalReceiptPlans(SeasonalReceiptPlanStore store, SeasonalReceiptPlanQuery query) {
        return query.apply(store.list());
    }
}
