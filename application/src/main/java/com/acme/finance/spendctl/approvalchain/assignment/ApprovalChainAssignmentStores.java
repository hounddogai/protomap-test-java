package com.acme.finance.spendctl.approvalchain.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ApprovalChainAssignmentStores {
    private ApprovalChainAssignmentStores() {}

    public static ApprovalChainAssignmentStore newMemoryApprovalChainAssignmentStore() {
        return new MemoryApprovalChainAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static ApprovalChainAssignmentStore newCachedApprovalChainAssignmentStore(ApprovalChainAssignmentStore inner, int ttl, Clock clock) {
        return new CachedApprovalChainAssignmentStore(
                inner,
                Caches.<ApprovalChainAssignment>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ApprovalChainAssignment> findApprovalChainAssignments(ApprovalChainAssignmentStore store, ApprovalChainAssignmentQuery query) {
        return query.apply(store.list());
    }
}
