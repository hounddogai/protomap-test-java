package com.acme.finance.investor.allocation.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackAllocationDraftStores {
    private FallbackAllocationDraftStores() {}

    public static FallbackAllocationDraftStore newMemoryFallbackAllocationDraftStore() {
        return new MemoryFallbackAllocationDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackAllocationDraftStore newCachedFallbackAllocationDraftStore(FallbackAllocationDraftStore inner, int ttl, Clock clock) {
        return new CachedFallbackAllocationDraftStore(
                inner,
                Caches.<FallbackAllocationDraft>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<FallbackAllocationDraft> findFallbackAllocationDrafts(FallbackAllocationDraftStore store, FallbackAllocationDraftQuery query) {
        return query.apply(store.list());
    }
}
