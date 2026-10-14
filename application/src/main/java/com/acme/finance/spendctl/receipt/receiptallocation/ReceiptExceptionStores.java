package com.acme.finance.spendctl.receipt.receiptallocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReceiptExceptionStores {
    private ReceiptExceptionStores() {}

    public static ReceiptExceptionStore newMemoryReceiptExceptionStore() {
        return new MemoryReceiptExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReceiptExceptionStore newCachedReceiptExceptionStore(ReceiptExceptionStore inner, int ttl, Clock clock) {
        return new CachedReceiptExceptionStore(inner, Caches.<ReceiptException>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ReceiptException> findReceiptExceptions(ReceiptExceptionStore store, ReceiptExceptionQuery query) {
        return query.apply(store.list());
    }
}
