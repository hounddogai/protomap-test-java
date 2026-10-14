package com.acme.finance.regreport.filing.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedFilingAuditStores {
    private BatchedFilingAuditStores() {}

    public static BatchedFilingAuditStore newMemoryBatchedFilingAuditStore() {
        return new MemoryBatchedFilingAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedFilingAuditStore newCachedBatchedFilingAuditStore(BatchedFilingAuditStore inner, int ttl, Clock clock) {
        return new CachedBatchedFilingAuditStore(inner, Caches.<BatchedFilingAudit>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<BatchedFilingAudit> findBatchedFilingAudits(BatchedFilingAuditStore store, BatchedFilingAuditQuery query) {
        return query.apply(store.list());
    }
}
