package com.acme.finance.fpna.allocation.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedAllocationDraftStores {
    private CappedAllocationDraftStores() {}

    public static CappedAllocationDraftStore newMemoryCappedAllocationDraftStore() {
        return new MemoryCappedAllocationDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedAllocationDraftStore newCachedCappedAllocationDraftStore(CappedAllocationDraftStore inner, int ttl, Clock clock) {
        return new CachedCappedAllocationDraftStore(
                inner,
                Caches.<CappedAllocationDraft>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<CappedAllocationDraft> findCappedAllocationDrafts(CappedAllocationDraftStore store, CappedAllocationDraftQuery query) {
        return query.apply(store.list());
    }
}
