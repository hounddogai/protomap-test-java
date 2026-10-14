package com.acme.finance.investor.allocation.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationDraftStores {
    private AllocationDraftStores() {}

    public static AllocationDraftStore newMemoryAllocationDraftStore() {
        return new MemoryAllocationDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationDraftStore newCachedAllocationDraftStore(AllocationDraftStore inner, int ttl, Clock clock) {
        return new CachedAllocationDraftStore(inner, Caches.<AllocationDraft>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<AllocationDraft> findAllocationDrafts(AllocationDraftStore store, AllocationDraftQuery query) {
        return query.apply(store.list());
    }
}
