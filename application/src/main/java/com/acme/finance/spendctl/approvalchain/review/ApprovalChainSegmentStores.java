package com.acme.finance.spendctl.approvalchain.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ApprovalChainSegmentStores {
    private ApprovalChainSegmentStores() {}

    public static ApprovalChainSegmentStore newMemoryApprovalChainSegmentStore() {
        return new MemoryApprovalChainSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static ApprovalChainSegmentStore newCachedApprovalChainSegmentStore(ApprovalChainSegmentStore inner, int ttl, Clock clock) {
        return new CachedApprovalChainSegmentStore(
                inner,
                Caches.<ApprovalChainSegment>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ApprovalChainSegment> findApprovalChainSegments(ApprovalChainSegmentStore store, ApprovalChainSegmentQuery query) {
        return query.apply(store.list());
    }
}
