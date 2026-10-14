package com.acme.finance.spendctl.approvalchain.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredApprovalChainEstimateStores {
    private TieredApprovalChainEstimateStores() {}

    public static TieredApprovalChainEstimateStore newMemoryTieredApprovalChainEstimateStore() {
        return new MemoryTieredApprovalChainEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredApprovalChainEstimateStore newCachedTieredApprovalChainEstimateStore(TieredApprovalChainEstimateStore inner, int ttl, Clock clock) {
        return new CachedTieredApprovalChainEstimateStore(
                inner,
                Caches.<TieredApprovalChainEstimate>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<TieredApprovalChainEstimate> findTieredApprovalChainEstimates(TieredApprovalChainEstimateStore store, TieredApprovalChainEstimateQuery query) {
        return query.apply(store.list());
    }
}
