package com.acme.finance.cashmgmt.forecast.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ForecastRecordStores {
    private ForecastRecordStores() {}

    public static ForecastRecordStore newMemoryForecastRecordStore() {
        return new MemoryForecastRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static ForecastRecordStore newCachedForecastRecordStore(ForecastRecordStore inner, int ttl, Clock clock) {
        return new CachedForecastRecordStore(inner, Caches.<ForecastRecord>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ForecastRecord> findForecastRecords(ForecastRecordStore store, ForecastRecordQuery query) {
        return query.apply(store.list());
    }
}
