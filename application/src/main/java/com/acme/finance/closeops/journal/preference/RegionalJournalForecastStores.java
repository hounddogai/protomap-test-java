package com.acme.finance.closeops.journal.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalJournalForecastStores {
    private RegionalJournalForecastStores() {}

    public static RegionalJournalForecastStore newMemoryRegionalJournalForecastStore() {
        return new MemoryRegionalJournalForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalJournalForecastStore newCachedRegionalJournalForecastStore(RegionalJournalForecastStore inner, int ttl, Clock clock) {
        return new CachedRegionalJournalForecastStore(
                inner,
                Caches.<RegionalJournalForecast>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RegionalJournalForecast> findRegionalJournalForecasts(RegionalJournalForecastStore store, RegionalJournalForecastQuery query) {
        return query.apply(store.list());
    }
}
