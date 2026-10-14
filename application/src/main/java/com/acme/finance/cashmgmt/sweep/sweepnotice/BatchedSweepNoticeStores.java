package com.acme.finance.cashmgmt.sweep.sweepnotice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedSweepNoticeStores {
    private BatchedSweepNoticeStores() {}

    public static BatchedSweepNoticeStore newMemoryBatchedSweepNoticeStore() {
        return new MemoryBatchedSweepNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedSweepNoticeStore newCachedBatchedSweepNoticeStore(BatchedSweepNoticeStore inner, int ttl, Clock clock) {
        return new CachedBatchedSweepNoticeStore(inner, Caches.<BatchedSweepNotice>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<BatchedSweepNotice> findBatchedSweepNotices(BatchedSweepNoticeStore store, BatchedSweepNoticeQuery query) {
        return query.apply(store.list());
    }
}
