package com.acme.finance.spendctl.receipt.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReceiptVarianceStores {
    private ReceiptVarianceStores() {}

    public static ReceiptVarianceStore newMemoryReceiptVarianceStore() {
        return new MemoryReceiptVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReceiptVarianceStore newCachedReceiptVarianceStore(ReceiptVarianceStore inner, int ttl, Clock clock) {
        return new CachedReceiptVarianceStore(inner, Caches.<ReceiptVariance>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ReceiptVariance> findReceiptVariances(ReceiptVarianceStore store, ReceiptVarianceQuery query) {
        return query.apply(store.list());
    }
}
