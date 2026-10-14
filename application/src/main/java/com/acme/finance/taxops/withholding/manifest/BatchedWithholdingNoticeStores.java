package com.acme.finance.taxops.withholding.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedWithholdingNoticeStores {
    private BatchedWithholdingNoticeStores() {}

    public static BatchedWithholdingNoticeStore newMemoryBatchedWithholdingNoticeStore() {
        return new MemoryBatchedWithholdingNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedWithholdingNoticeStore newCachedBatchedWithholdingNoticeStore(BatchedWithholdingNoticeStore inner, int ttl, Clock clock) {
        return new CachedBatchedWithholdingNoticeStore(
                inner,
                Caches.<BatchedWithholdingNotice>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<BatchedWithholdingNotice> findBatchedWithholdingNotices(BatchedWithholdingNoticeStore store, BatchedWithholdingNoticeQuery query) {
        return query.apply(store.list());
    }
}
