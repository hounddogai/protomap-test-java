package com.acme.finance.investor.fund.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientFundBatchStores {
    private LenientFundBatchStores() {}

    public static LenientFundBatchStore newMemoryLenientFundBatchStore() {
        return new MemoryLenientFundBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientFundBatchStore newCachedLenientFundBatchStore(LenientFundBatchStore inner, int ttl, Clock clock) {
        return new CachedLenientFundBatchStore(inner, Caches.<LenientFundBatch>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<LenientFundBatch> findLenientFundBatches(LenientFundBatchStore store, LenientFundBatchQuery query) {
        return query.apply(store.list());
    }
}
