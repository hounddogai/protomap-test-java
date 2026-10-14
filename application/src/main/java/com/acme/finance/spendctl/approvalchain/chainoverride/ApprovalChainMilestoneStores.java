package com.acme.finance.spendctl.approvalchain.chainoverride;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ApprovalChainMilestoneStores {
    private ApprovalChainMilestoneStores() {}

    public static ApprovalChainMilestoneStore newMemoryApprovalChainMilestoneStore() {
        return new MemoryApprovalChainMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static ApprovalChainMilestoneStore newCachedApprovalChainMilestoneStore(ApprovalChainMilestoneStore inner, int ttl, Clock clock) {
        return new CachedApprovalChainMilestoneStore(
                inner,
                Caches.<ApprovalChainMilestone>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ApprovalChainMilestone> findApprovalChainMilestones(ApprovalChainMilestoneStore store, ApprovalChainMilestoneQuery query) {
        return query.apply(store.list());
    }
}
