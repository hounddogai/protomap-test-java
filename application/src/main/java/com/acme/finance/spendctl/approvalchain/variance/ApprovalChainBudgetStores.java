package com.acme.finance.spendctl.approvalchain.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ApprovalChainBudgetStores {
    private ApprovalChainBudgetStores() {}

    public static ApprovalChainBudgetStore newMemoryApprovalChainBudgetStore() {
        return new MemoryApprovalChainBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static ApprovalChainBudgetStore newCachedApprovalChainBudgetStore(ApprovalChainBudgetStore inner, int ttl, Clock clock) {
        return new CachedApprovalChainBudgetStore(
                inner,
                Caches.<ApprovalChainBudget>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ApprovalChainBudget> findApprovalChainBudgets(ApprovalChainBudgetStore store, ApprovalChainBudgetQuery query) {
        return query.apply(store.list());
    }
}
