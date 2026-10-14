package com.acme.finance.leasing.remeasurement.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RemeasurementNoticeStores {
    private RemeasurementNoticeStores() {}

    public static RemeasurementNoticeStore newMemoryRemeasurementNoticeStore() {
        return new MemoryRemeasurementNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static RemeasurementNoticeStore newCachedRemeasurementNoticeStore(RemeasurementNoticeStore inner, int ttl, Clock clock) {
        return new CachedRemeasurementNoticeStore(
                inner,
                Caches.<RemeasurementNotice>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RemeasurementNotice> findRemeasurementNotices(RemeasurementNoticeStore store, RemeasurementNoticeQuery query) {
        return query.apply(store.list());
    }
}
