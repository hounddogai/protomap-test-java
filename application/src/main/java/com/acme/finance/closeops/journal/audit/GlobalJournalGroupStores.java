package com.acme.finance.closeops.journal.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalJournalGroupStores {
    private GlobalJournalGroupStores() {}

    public static GlobalJournalGroupStore newMemoryGlobalJournalGroupStore() {
        return new MemoryGlobalJournalGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalJournalGroupStore newCachedGlobalJournalGroupStore(GlobalJournalGroupStore inner, int ttl, Clock clock) {
        return new CachedGlobalJournalGroupStore(inner, Caches.<GlobalJournalGroup>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<GlobalJournalGroup> findGlobalJournalGroups(GlobalJournalGroupStore store, GlobalJournalGroupQuery query) {
        return query.apply(store.list());
    }
}
