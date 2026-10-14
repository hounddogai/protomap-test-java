package com.acme.finance.regreport.submission.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualSubmissionRecordStores {
    private ManualSubmissionRecordStores() {}

    public static ManualSubmissionRecordStore newMemoryManualSubmissionRecordStore() {
        return new MemoryManualSubmissionRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualSubmissionRecordStore newCachedManualSubmissionRecordStore(ManualSubmissionRecordStore inner, int ttl, Clock clock) {
        return new CachedManualSubmissionRecordStore(
                inner,
                Caches.<ManualSubmissionRecord>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ManualSubmissionRecord> findManualSubmissionRecords(ManualSubmissionRecordStore store, ManualSubmissionRecordQuery query) {
        return query.apply(store.list());
    }
}
