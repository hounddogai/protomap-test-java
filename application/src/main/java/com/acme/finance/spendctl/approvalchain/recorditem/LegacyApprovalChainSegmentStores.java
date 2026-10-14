package com.acme.finance.spendctl.approvalchain.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyApprovalChainSegmentStores {
    private LegacyApprovalChainSegmentStores() {}

    public static LegacyApprovalChainSegmentStore newMemoryLegacyApprovalChainSegmentStore() {
        return new MemoryLegacyApprovalChainSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyApprovalChainSegmentStore newCachedLegacyApprovalChainSegmentStore(LegacyApprovalChainSegmentStore inner, int ttl, Clock clock) {
        return new CachedLegacyApprovalChainSegmentStore(
                inner,
                Caches.<LegacyApprovalChainSegment>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<LegacyApprovalChainSegment> findLegacyApprovalChainSegments(LegacyApprovalChainSegmentStore store, LegacyApprovalChainSegmentQuery query) {
        return query.apply(store.list());
    }
}
