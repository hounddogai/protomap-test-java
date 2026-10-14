package com.acme.finance.spendctl.purchasecard.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PurchaseCardAdjustmentStores {
    private PurchaseCardAdjustmentStores() {}

    public static PurchaseCardAdjustmentStore newMemoryPurchaseCardAdjustmentStore() {
        return new MemoryPurchaseCardAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static PurchaseCardAdjustmentStore newCachedPurchaseCardAdjustmentStore(PurchaseCardAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedPurchaseCardAdjustmentStore(
                inner,
                Caches.<PurchaseCardAdjustment>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PurchaseCardAdjustment> findPurchaseCardAdjustments(PurchaseCardAdjustmentStore store, PurchaseCardAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
