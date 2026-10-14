package com.acme.finance.spendctl.receipt.receiptquota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReceiptRequestStores {
    private ReceiptRequestStores() {}

    public static ReceiptRequestStore newMemoryReceiptRequestStore() {
        return new MemoryReceiptRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReceiptRequestStore newCachedReceiptRequestStore(ReceiptRequestStore inner, int ttl, Clock clock) {
        return new CachedReceiptRequestStore(inner, Caches.<ReceiptRequest>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ReceiptRequest> findReceiptRequests(ReceiptRequestStore store, ReceiptRequestQuery query) {
        return query.apply(store.list());
    }
}
