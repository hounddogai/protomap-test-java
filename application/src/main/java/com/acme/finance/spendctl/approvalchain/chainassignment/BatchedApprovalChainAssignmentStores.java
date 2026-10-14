package com.acme.finance.spendctl.approvalchain.chainassignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedApprovalChainAssignmentStores {
    private BatchedApprovalChainAssignmentStores() {}

    public static BatchedApprovalChainAssignmentStore newMemoryBatchedApprovalChainAssignmentStore() {
        return new MemoryBatchedApprovalChainAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedApprovalChainAssignmentStore newCachedBatchedApprovalChainAssignmentStore(BatchedApprovalChainAssignmentStore inner, int ttl, Clock clock) {
        return new CachedBatchedApprovalChainAssignmentStore(
                inner,
                Caches.<BatchedApprovalChainAssignment>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<BatchedApprovalChainAssignment> findBatchedApprovalChainAssignments(BatchedApprovalChainAssignmentStore store, BatchedApprovalChainAssignmentQuery query) {
        return query.apply(store.list());
    }
}
