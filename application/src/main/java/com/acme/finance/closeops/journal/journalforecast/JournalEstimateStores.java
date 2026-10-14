package com.acme.finance.closeops.journal.journalforecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class JournalEstimateStores {
    private JournalEstimateStores() {}

    public static JournalEstimateStore newMemoryJournalEstimateStore() {
        return new MemoryJournalEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static JournalEstimateStore newCachedJournalEstimateStore(JournalEstimateStore inner, int ttl, Clock clock) {
        return new CachedJournalEstimateStore(inner, Caches.<JournalEstimate>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<JournalEstimate> findJournalEstimates(JournalEstimateStore store, JournalEstimateQuery query) {
        return query.apply(store.list());
    }
}
