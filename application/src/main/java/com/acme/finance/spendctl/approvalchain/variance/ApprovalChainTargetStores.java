package com.acme.finance.spendctl.approvalchain.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ApprovalChainTargetStores {
    private ApprovalChainTargetStores() {}

    public static ApprovalChainTargetStore newMemoryApprovalChainTargetStore() {
        return new MemoryApprovalChainTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static ApprovalChainTargetStore newCachedApprovalChainTargetStore(ApprovalChainTargetStore inner, int ttl, Clock clock) {
        return new CachedApprovalChainTargetStore(
                inner,
                Caches.<ApprovalChainTarget>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ApprovalChainTarget> findApprovalChainTargets(ApprovalChainTargetStore store, ApprovalChainTargetQuery query) {
        return query.apply(store.list());
    }
}
