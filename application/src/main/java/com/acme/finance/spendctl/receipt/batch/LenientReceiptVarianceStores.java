package com.acme.finance.spendctl.receipt.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientReceiptVarianceStores {
    private LenientReceiptVarianceStores() {}

    public static LenientReceiptVarianceStore newMemoryLenientReceiptVarianceStore() {
        return new MemoryLenientReceiptVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientReceiptVarianceStore newCachedLenientReceiptVarianceStore(LenientReceiptVarianceStore inner, int ttl, Clock clock) {
        return new CachedLenientReceiptVarianceStore(
                inner,
                Caches.<LenientReceiptVariance>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<LenientReceiptVariance> findLenientReceiptVariances(LenientReceiptVarianceStore store, LenientReceiptVarianceQuery query) {
        return query.apply(store.list());
    }
}
