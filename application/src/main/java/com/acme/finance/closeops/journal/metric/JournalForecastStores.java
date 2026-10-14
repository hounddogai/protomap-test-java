package com.acme.finance.closeops.journal.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class JournalForecastStores {
    private JournalForecastStores() {}

    public static JournalForecastStore newMemoryJournalForecastStore() {
        return new MemoryJournalForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static JournalForecastStore newCachedJournalForecastStore(JournalForecastStore inner, int ttl, Clock clock) {
        return new CachedJournalForecastStore(inner, Caches.<JournalForecast>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<JournalForecast> findJournalForecasts(JournalForecastStore store, JournalForecastQuery query) {
        return query.apply(store.list());
    }
}
