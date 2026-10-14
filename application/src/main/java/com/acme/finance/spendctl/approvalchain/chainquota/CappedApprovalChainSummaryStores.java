package com.acme.finance.spendctl.approvalchain.chainquota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedApprovalChainSummaryStores {
    private CappedApprovalChainSummaryStores() {}

    public static CappedApprovalChainSummaryStore newMemoryCappedApprovalChainSummaryStore() {
        return new MemoryCappedApprovalChainSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedApprovalChainSummaryStore newCachedCappedApprovalChainSummaryStore(CappedApprovalChainSummaryStore inner, int ttl, Clock clock) {
        return new CachedCappedApprovalChainSummaryStore(
                inner,
                Caches.<CappedApprovalChainSummary>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<CappedApprovalChainSummary> findCappedApprovalChainSummaries(CappedApprovalChainSummaryStore store, CappedApprovalChainSummaryQuery query) {
        return query.apply(store.list());
    }
}
