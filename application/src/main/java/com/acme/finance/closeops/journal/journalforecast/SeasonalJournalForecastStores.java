package com.acme.finance.closeops.journal.journalforecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalJournalForecastStores {
    private SeasonalJournalForecastStores() {}

    public static SeasonalJournalForecastStore newMemorySeasonalJournalForecastStore() {
        return new MemorySeasonalJournalForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalJournalForecastStore newCachedSeasonalJournalForecastStore(SeasonalJournalForecastStore inner, int ttl, Clock clock) {
        return new CachedSeasonalJournalForecastStore(
                inner,
                Caches.<SeasonalJournalForecast>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalJournalForecast> findSeasonalJournalForecasts(SeasonalJournalForecastStore store, SeasonalJournalForecastQuery query) {
        return query.apply(store.list());
    }
}
