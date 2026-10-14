package com.acme.finance.spendctl.approvalchain.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveApprovalChainBudgetStores {
    private AdaptiveApprovalChainBudgetStores() {}

    public static AdaptiveApprovalChainBudgetStore newMemoryAdaptiveApprovalChainBudgetStore() {
        return new MemoryAdaptiveApprovalChainBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveApprovalChainBudgetStore newCachedAdaptiveApprovalChainBudgetStore(AdaptiveApprovalChainBudgetStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveApprovalChainBudgetStore(
                inner,
                Caches.<AdaptiveApprovalChainBudget>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveApprovalChainBudget> findAdaptiveApprovalChainBudgets(AdaptiveApprovalChainBudgetStore store, AdaptiveApprovalChainBudgetQuery query) {
        return query.apply(store.list());
    }
}
