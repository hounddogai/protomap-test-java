package com.acme.finance.closeops.journal.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class JournalSummaryStores {
    private JournalSummaryStores() {}

    public static JournalSummaryStore newMemoryJournalSummaryStore() {
        return new MemoryJournalSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static JournalSummaryStore newCachedJournalSummaryStore(JournalSummaryStore inner, int ttl, Clock clock) {
        return new CachedJournalSummaryStore(inner, Caches.<JournalSummary>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<JournalSummary> findJournalSummaries(JournalSummaryStore store, JournalSummaryQuery query) {
        return query.apply(store.list());
    }
}
