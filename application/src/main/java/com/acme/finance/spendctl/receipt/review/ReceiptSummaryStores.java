package com.acme.finance.spendctl.receipt.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReceiptSummaryStores {
    private ReceiptSummaryStores() {}

    public static ReceiptSummaryStore newMemoryReceiptSummaryStore() {
        return new MemoryReceiptSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReceiptSummaryStore newCachedReceiptSummaryStore(ReceiptSummaryStore inner, int ttl, Clock clock) {
        return new CachedReceiptSummaryStore(inner, Caches.<ReceiptSummary>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ReceiptSummary> findReceiptSummaries(ReceiptSummaryStore store, ReceiptSummaryQuery query) {
        return query.apply(store.list());
    }
}
