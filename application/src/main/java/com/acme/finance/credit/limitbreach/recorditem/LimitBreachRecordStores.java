package com.acme.finance.credit.limitbreach.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LimitBreachRecordStores {
    private LimitBreachRecordStores() {}

    public static LimitBreachRecordStore newMemoryLimitBreachRecordStore() {
        return new MemoryLimitBreachRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static LimitBreachRecordStore newCachedLimitBreachRecordStore(LimitBreachRecordStore inner, int ttl, Clock clock) {
        return new CachedLimitBreachRecordStore(inner, Caches.<LimitBreachRecord>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<LimitBreachRecord> findLimitBreachRecords(LimitBreachRecordStore store, LimitBreachRecordQuery query) {
        return query.apply(store.list());
    }
}
