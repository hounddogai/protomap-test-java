package com.acme.finance.taxops.filing.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingRecordStores {
    private FilingRecordStores() {}

    public static FilingRecordStore newMemoryFilingRecordStore() {
        return new MemoryFilingRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingRecordStore newCachedFilingRecordStore(FilingRecordStore inner, int ttl, Clock clock) {
        return new CachedFilingRecordStore(inner, Caches.<FilingRecord>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<FilingRecord> findFilingRecords(FilingRecordStore store, FilingRecordQuery query) {
        return query.apply(store.list());
    }
}
