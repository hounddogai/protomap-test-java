package com.acme.finance.spendctl.purchasecard.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PurchaseCardPlanStores {
    private PurchaseCardPlanStores() {}

    public static PurchaseCardPlanStore newMemoryPurchaseCardPlanStore() {
        return new MemoryPurchaseCardPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static PurchaseCardPlanStore newCachedPurchaseCardPlanStore(PurchaseCardPlanStore inner, int ttl, Clock clock) {
        return new CachedPurchaseCardPlanStore(inner, Caches.<PurchaseCardPlan>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<PurchaseCardPlan> findPurchaseCardPlans(PurchaseCardPlanStore store, PurchaseCardPlanQuery query) {
        return query.apply(store.list());
    }
}
