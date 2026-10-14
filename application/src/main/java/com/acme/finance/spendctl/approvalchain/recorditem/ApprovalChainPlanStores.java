package com.acme.finance.spendctl.approvalchain.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ApprovalChainPlanStores {
    private ApprovalChainPlanStores() {}

    public static ApprovalChainPlanStore newMemoryApprovalChainPlanStore() {
        return new MemoryApprovalChainPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static ApprovalChainPlanStore newCachedApprovalChainPlanStore(ApprovalChainPlanStore inner, int ttl, Clock clock) {
        return new CachedApprovalChainPlanStore(inner, Caches.<ApprovalChainPlan>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ApprovalChainPlan> findApprovalChainPlans(ApprovalChainPlanStore store, ApprovalChainPlanQuery query) {
        return query.apply(store.list());
    }
}
