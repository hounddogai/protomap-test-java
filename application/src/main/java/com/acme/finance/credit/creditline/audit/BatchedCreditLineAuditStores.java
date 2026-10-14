package com.acme.finance.credit.creditline.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedCreditLineAuditStores {
    private BatchedCreditLineAuditStores() {}

    public static BatchedCreditLineAuditStore newMemoryBatchedCreditLineAuditStore() {
        return new MemoryBatchedCreditLineAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedCreditLineAuditStore newCachedBatchedCreditLineAuditStore(BatchedCreditLineAuditStore inner, int ttl, Clock clock) {
        return new CachedBatchedCreditLineAuditStore(
                inner,
                Caches.<BatchedCreditLineAudit>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<BatchedCreditLineAudit> findBatchedCreditLineAudits(BatchedCreditLineAuditStore store, BatchedCreditLineAuditQuery query) {
        return query.apply(store.list());
    }
}
