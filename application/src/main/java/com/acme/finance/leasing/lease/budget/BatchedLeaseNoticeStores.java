package com.acme.finance.leasing.lease.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedLeaseNoticeStores {
    private BatchedLeaseNoticeStores() {}

    public static BatchedLeaseNoticeStore newMemoryBatchedLeaseNoticeStore() {
        return new MemoryBatchedLeaseNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedLeaseNoticeStore newCachedBatchedLeaseNoticeStore(BatchedLeaseNoticeStore inner, int ttl, Clock clock) {
        return new CachedBatchedLeaseNoticeStore(inner, Caches.<BatchedLeaseNotice>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<BatchedLeaseNotice> findBatchedLeaseNotices(BatchedLeaseNoticeStore store, BatchedLeaseNoticeQuery query) {
        return query.apply(store.list());
    }
}
