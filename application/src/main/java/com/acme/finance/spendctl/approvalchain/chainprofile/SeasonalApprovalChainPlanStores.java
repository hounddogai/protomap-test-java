package com.acme.finance.spendctl.approvalchain.chainprofile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalApprovalChainPlanStores {
    private SeasonalApprovalChainPlanStores() {}

    public static SeasonalApprovalChainPlanStore newMemorySeasonalApprovalChainPlanStore() {
        return new MemorySeasonalApprovalChainPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalApprovalChainPlanStore newCachedSeasonalApprovalChainPlanStore(SeasonalApprovalChainPlanStore inner, int ttl, Clock clock) {
        return new CachedSeasonalApprovalChainPlanStore(
                inner,
                Caches.<SeasonalApprovalChainPlan>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalApprovalChainPlan> findSeasonalApprovalChainPlans(SeasonalApprovalChainPlanStore store, SeasonalApprovalChainPlanQuery query) {
        return query.apply(store.list());
    }
}
