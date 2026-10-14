package com.acme.finance.revrec.deferral.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DeferralBatchStores {
    private DeferralBatchStores() {}

    public static DeferralBatchStore newMemoryDeferralBatchStore() {
        return new MemoryDeferralBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static DeferralBatchStore newCachedDeferralBatchStore(DeferralBatchStore inner, int ttl, Clock clock) {
        return new CachedDeferralBatchStore(inner, Caches.<DeferralBatch>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<DeferralBatch> findDeferralBatches(DeferralBatchStore store, DeferralBatchQuery query) {
        return query.apply(store.list());
    }
}
