package com.acme.finance.spendctl.purchasecard.cardmilestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalPurchaseCardAdjustmentStores {
    private RegionalPurchaseCardAdjustmentStores() {}

    public static RegionalPurchaseCardAdjustmentStore newMemoryRegionalPurchaseCardAdjustmentStore() {
        return new MemoryRegionalPurchaseCardAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalPurchaseCardAdjustmentStore newCachedRegionalPurchaseCardAdjustmentStore(RegionalPurchaseCardAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedRegionalPurchaseCardAdjustmentStore(
                inner,
                Caches.<RegionalPurchaseCardAdjustment>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<RegionalPurchaseCardAdjustment> findRegionalPurchaseCardAdjustments(RegionalPurchaseCardAdjustmentStore store, RegionalPurchaseCardAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
