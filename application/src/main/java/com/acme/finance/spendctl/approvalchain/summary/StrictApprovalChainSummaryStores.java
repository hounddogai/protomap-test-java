package com.acme.finance.spendctl.approvalchain.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictApprovalChainSummaryStores {
    private StrictApprovalChainSummaryStores() {}

    public static StrictApprovalChainSummaryStore newMemoryStrictApprovalChainSummaryStore() {
        return new MemoryStrictApprovalChainSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictApprovalChainSummaryStore newCachedStrictApprovalChainSummaryStore(StrictApprovalChainSummaryStore inner, int ttl, Clock clock) {
        return new CachedStrictApprovalChainSummaryStore(
                inner,
                Caches.<StrictApprovalChainSummary>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<StrictApprovalChainSummary> findStrictApprovalChainSummaries(StrictApprovalChainSummaryStore store, StrictApprovalChainSummaryQuery query) {
        return query.apply(store.list());
    }
}
