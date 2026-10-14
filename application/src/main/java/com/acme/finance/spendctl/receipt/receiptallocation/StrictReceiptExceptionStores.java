package com.acme.finance.spendctl.receipt.receiptallocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictReceiptExceptionStores {
    private StrictReceiptExceptionStores() {}

    public static StrictReceiptExceptionStore newMemoryStrictReceiptExceptionStore() {
        return new MemoryStrictReceiptExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictReceiptExceptionStore newCachedStrictReceiptExceptionStore(StrictReceiptExceptionStore inner, int ttl, Clock clock) {
        return new CachedStrictReceiptExceptionStore(
                inner,
                Caches.<StrictReceiptException>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<StrictReceiptException> findStrictReceiptExceptions(StrictReceiptExceptionStore store, StrictReceiptExceptionQuery query) {
        return query.apply(store.list());
    }
}
