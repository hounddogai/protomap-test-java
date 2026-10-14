package com.acme.finance.spendctl.approvalchain.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedApprovalChainCycleStores {
    private BatchedApprovalChainCycleStores() {}

    public static BatchedApprovalChainCycleStore newMemoryBatchedApprovalChainCycleStore() {
        return new MemoryBatchedApprovalChainCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedApprovalChainCycleStore newCachedBatchedApprovalChainCycleStore(BatchedApprovalChainCycleStore inner, int ttl, Clock clock) {
        return new CachedBatchedApprovalChainCycleStore(
                inner,
                Caches.<BatchedApprovalChainCycle>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<BatchedApprovalChainCycle> findBatchedApprovalChainCycles(BatchedApprovalChainCycleStore store, BatchedApprovalChainCycleQuery query) {
        return query.apply(store.list());
    }
}
