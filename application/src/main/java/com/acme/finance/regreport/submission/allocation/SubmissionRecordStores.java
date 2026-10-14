package com.acme.finance.regreport.submission.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SubmissionRecordStores {
    private SubmissionRecordStores() {}

    public static SubmissionRecordStore newMemorySubmissionRecordStore() {
        return new MemorySubmissionRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static SubmissionRecordStore newCachedSubmissionRecordStore(SubmissionRecordStore inner, int ttl, Clock clock) {
        return new CachedSubmissionRecordStore(inner, Caches.<SubmissionRecord>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<SubmissionRecord> findSubmissionRecords(SubmissionRecordStore store, SubmissionRecordQuery query) {
        return query.apply(store.list());
    }
}
