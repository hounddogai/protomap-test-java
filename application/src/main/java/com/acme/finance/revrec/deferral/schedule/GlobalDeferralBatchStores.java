package com.acme.finance.revrec.deferral.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalDeferralBatchStores {
    private GlobalDeferralBatchStores() {}

    public static GlobalDeferralBatchStore newMemoryGlobalDeferralBatchStore() {
        return new MemoryGlobalDeferralBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalDeferralBatchStore newCachedGlobalDeferralBatchStore(GlobalDeferralBatchStore inner, int ttl, Clock clock) {
        return new CachedGlobalDeferralBatchStore(
                inner,
                Caches.<GlobalDeferralBatch>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<GlobalDeferralBatch> findGlobalDeferralBatches(GlobalDeferralBatchStore store, GlobalDeferralBatchQuery query) {
        return query.apply(store.list());
    }
}
