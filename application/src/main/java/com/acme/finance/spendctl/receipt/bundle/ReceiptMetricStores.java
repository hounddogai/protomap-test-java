package com.acme.finance.spendctl.receipt.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReceiptMetricStores {
    private ReceiptMetricStores() {}

    public static ReceiptMetricStore newMemoryReceiptMetricStore() {
        return new MemoryReceiptMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReceiptMetricStore newCachedReceiptMetricStore(ReceiptMetricStore inner, int ttl, Clock clock) {
        return new CachedReceiptMetricStore(inner, Caches.<ReceiptMetric>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ReceiptMetric> findReceiptMetrics(ReceiptMetricStore store, ReceiptMetricQuery query) {
        return query.apply(store.list());
    }
}
