package com.acme.finance.spendctl.receipt.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReceiptPlanStores {
    private ReceiptPlanStores() {}

    public static ReceiptPlanStore newMemoryReceiptPlanStore() {
        return new MemoryReceiptPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReceiptPlanStore newCachedReceiptPlanStore(ReceiptPlanStore inner, int ttl, Clock clock) {
        return new CachedReceiptPlanStore(inner, Caches.<ReceiptPlan>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ReceiptPlan> findReceiptPlans(ReceiptPlanStore store, ReceiptPlanQuery query) {
        return query.apply(store.list());
    }
}
