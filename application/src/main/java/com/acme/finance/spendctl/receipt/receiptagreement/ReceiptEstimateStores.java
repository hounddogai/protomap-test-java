package com.acme.finance.spendctl.receipt.receiptagreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReceiptEstimateStores {
    private ReceiptEstimateStores() {}

    public static ReceiptEstimateStore newMemoryReceiptEstimateStore() {
        return new MemoryReceiptEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReceiptEstimateStore newCachedReceiptEstimateStore(ReceiptEstimateStore inner, int ttl, Clock clock) {
        return new CachedReceiptEstimateStore(inner, Caches.<ReceiptEstimate>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ReceiptEstimate> findReceiptEstimates(ReceiptEstimateStore store, ReceiptEstimateQuery query) {
        return query.apply(store.list());
    }
}
