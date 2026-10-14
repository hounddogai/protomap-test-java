package com.acme.finance.spendctl.approvalchain.chainoverride;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ApprovalChainEstimateStores {
    private ApprovalChainEstimateStores() {}

    public static ApprovalChainEstimateStore newMemoryApprovalChainEstimateStore() {
        return new MemoryApprovalChainEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static ApprovalChainEstimateStore newCachedApprovalChainEstimateStore(ApprovalChainEstimateStore inner, int ttl, Clock clock) {
        return new CachedApprovalChainEstimateStore(
                inner,
                Caches.<ApprovalChainEstimate>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ApprovalChainEstimate> findApprovalChainEstimates(ApprovalChainEstimateStore store, ApprovalChainEstimateQuery query) {
        return query.apply(store.list());
    }
}
