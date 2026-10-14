package com.acme.finance.closeops.journal.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class JournalMetricStores {
    private JournalMetricStores() {}

    public static JournalMetricStore newMemoryJournalMetricStore() {
        return new MemoryJournalMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static JournalMetricStore newCachedJournalMetricStore(JournalMetricStore inner, int ttl, Clock clock) {
        return new CachedJournalMetricStore(inner, Caches.<JournalMetric>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<JournalMetric> findJournalMetrics(JournalMetricStore store, JournalMetricQuery query) {
        return query.apply(store.list());
    }
}
