package com.acme.finance.closeops.journal.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedJournalAllocationStores {
    private CappedJournalAllocationStores() {}

    public static CappedJournalAllocationStore newMemoryCappedJournalAllocationStore() {
        return new MemoryCappedJournalAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedJournalAllocationStore newCachedCappedJournalAllocationStore(CappedJournalAllocationStore inner, int ttl, Clock clock) {
        return new CachedCappedJournalAllocationStore(
                inner,
                Caches.<CappedJournalAllocation>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<CappedJournalAllocation> findCappedJournalAllocations(CappedJournalAllocationStore store, CappedJournalAllocationQuery query) {
        return query.apply(store.list());
    }
}
