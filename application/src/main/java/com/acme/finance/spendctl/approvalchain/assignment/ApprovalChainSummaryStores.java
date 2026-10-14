package com.acme.finance.spendctl.approvalchain.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ApprovalChainSummaryStores {
    private ApprovalChainSummaryStores() {}

    public static ApprovalChainSummaryStore newMemoryApprovalChainSummaryStore() {
        return new MemoryApprovalChainSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static ApprovalChainSummaryStore newCachedApprovalChainSummaryStore(ApprovalChainSummaryStore inner, int ttl, Clock clock) {
        return new CachedApprovalChainSummaryStore(
                inner,
                Caches.<ApprovalChainSummary>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ApprovalChainSummary> findApprovalChainSummaries(ApprovalChainSummaryStore store, ApprovalChainSummaryQuery query) {
        return query.apply(store.list());
    }
}
