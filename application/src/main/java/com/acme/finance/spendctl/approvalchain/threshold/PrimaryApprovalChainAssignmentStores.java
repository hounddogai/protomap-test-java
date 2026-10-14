package com.acme.finance.spendctl.approvalchain.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryApprovalChainAssignmentStores {
    private PrimaryApprovalChainAssignmentStores() {}

    public static PrimaryApprovalChainAssignmentStore newMemoryPrimaryApprovalChainAssignmentStore() {
        return new MemoryPrimaryApprovalChainAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryApprovalChainAssignmentStore newCachedPrimaryApprovalChainAssignmentStore(PrimaryApprovalChainAssignmentStore inner, int ttl, Clock clock) {
        return new CachedPrimaryApprovalChainAssignmentStore(
                inner,
                Caches.<PrimaryApprovalChainAssignment>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryApprovalChainAssignment> findPrimaryApprovalChainAssignments(PrimaryApprovalChainAssignmentStore store, PrimaryApprovalChainAssignmentQuery query) {
        return query.apply(store.list());
    }
}
