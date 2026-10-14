package com.acme.finance.spendctl.approvalchain.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ApprovalChainMetricStores {
    private ApprovalChainMetricStores() {}

    public static ApprovalChainMetricStore newMemoryApprovalChainMetricStore() {
        return new MemoryApprovalChainMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static ApprovalChainMetricStore newCachedApprovalChainMetricStore(ApprovalChainMetricStore inner, int ttl, Clock clock) {
        return new CachedApprovalChainMetricStore(
                inner,
                Caches.<ApprovalChainMetric>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ApprovalChainMetric> findApprovalChainMetrics(ApprovalChainMetricStore store, ApprovalChainMetricQuery query) {
        return query.apply(store.list());
    }
}
