package com.acme.finance.cashmgmt.forecast.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ForecastNoticeStores {
    private ForecastNoticeStores() {}

    public static ForecastNoticeStore newMemoryForecastNoticeStore() {
        return new MemoryForecastNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static ForecastNoticeStore newCachedForecastNoticeStore(ForecastNoticeStore inner, int ttl, Clock clock) {
        return new CachedForecastNoticeStore(inner, Caches.<ForecastNotice>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ForecastNotice> findForecastNotices(ForecastNoticeStore store, ForecastNoticeQuery query) {
        return query.apply(store.list());
    }
}
