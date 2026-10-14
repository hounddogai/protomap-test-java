package com.acme.finance.closeops.journal.journalmapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalJournalGroupStores {
    private RegionalJournalGroupStores() {}

    public static RegionalJournalGroupStore newMemoryRegionalJournalGroupStore() {
        return new MemoryRegionalJournalGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalJournalGroupStore newCachedRegionalJournalGroupStore(RegionalJournalGroupStore inner, int ttl, Clock clock) {
        return new CachedRegionalJournalGroupStore(
                inner,
                Caches.<RegionalJournalGroup>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RegionalJournalGroup> findRegionalJournalGroups(RegionalJournalGroupStore store, RegionalJournalGroupQuery query) {
        return query.apply(store.list());
    }
}
