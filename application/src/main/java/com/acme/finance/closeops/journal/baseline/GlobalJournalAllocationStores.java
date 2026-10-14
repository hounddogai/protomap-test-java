package com.acme.finance.closeops.journal.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalJournalAllocationStores {
    private GlobalJournalAllocationStores() {}

    public static GlobalJournalAllocationStore newMemoryGlobalJournalAllocationStore() {
        return new MemoryGlobalJournalAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalJournalAllocationStore newCachedGlobalJournalAllocationStore(GlobalJournalAllocationStore inner, int ttl, Clock clock) {
        return new CachedGlobalJournalAllocationStore(
                inner,
                Caches.<GlobalJournalAllocation>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<GlobalJournalAllocation> findGlobalJournalAllocations(GlobalJournalAllocationStore store, GlobalJournalAllocationQuery query) {
        return query.apply(store.list());
    }
}
