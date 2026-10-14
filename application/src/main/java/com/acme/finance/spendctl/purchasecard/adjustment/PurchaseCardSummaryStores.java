package com.acme.finance.spendctl.purchasecard.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PurchaseCardSummaryStores {
    private PurchaseCardSummaryStores() {}

    public static PurchaseCardSummaryStore newMemoryPurchaseCardSummaryStore() {
        return new MemoryPurchaseCardSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static PurchaseCardSummaryStore newCachedPurchaseCardSummaryStore(PurchaseCardSummaryStore inner, int ttl, Clock clock) {
        return new CachedPurchaseCardSummaryStore(
                inner,
                Caches.<PurchaseCardSummary>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PurchaseCardSummary> findPurchaseCardSummaries(PurchaseCardSummaryStore store, PurchaseCardSummaryQuery query) {
        return query.apply(store.list());
    }
}
