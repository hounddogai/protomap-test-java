package com.acme.finance.investor.nav.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualNavRecordStores {
    private ManualNavRecordStores() {}

    public static ManualNavRecordStore newMemoryManualNavRecordStore() {
        return new MemoryManualNavRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualNavRecordStore newCachedManualNavRecordStore(ManualNavRecordStore inner, int ttl, Clock clock) {
        return new CachedManualNavRecordStore(inner, Caches.<ManualNavRecord>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ManualNavRecord> findManualNavRecords(ManualNavRecordStore store, ManualNavRecordQuery query) {
        return query.apply(store.list());
    }
}
