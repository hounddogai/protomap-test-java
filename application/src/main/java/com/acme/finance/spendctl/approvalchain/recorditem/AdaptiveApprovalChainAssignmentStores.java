package com.acme.finance.spendctl.approvalchain.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveApprovalChainAssignmentStores {
    private AdaptiveApprovalChainAssignmentStores() {}

    public static AdaptiveApprovalChainAssignmentStore newMemoryAdaptiveApprovalChainAssignmentStore() {
        return new MemoryAdaptiveApprovalChainAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveApprovalChainAssignmentStore newCachedAdaptiveApprovalChainAssignmentStore(AdaptiveApprovalChainAssignmentStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveApprovalChainAssignmentStore(
                inner,
                Caches.<AdaptiveApprovalChainAssignment>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveApprovalChainAssignment> findAdaptiveApprovalChainAssignments(AdaptiveApprovalChainAssignmentStore store, AdaptiveApprovalChainAssignmentQuery query) {
        return query.apply(store.list());
    }
}
