package com.acme.finance.spendctl.approvalchain.chainassignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ApprovalChainOverrideStores {
    private ApprovalChainOverrideStores() {}

    public static ApprovalChainOverrideStore newMemoryApprovalChainOverrideStore() {
        return new MemoryApprovalChainOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static ApprovalChainOverrideStore newCachedApprovalChainOverrideStore(ApprovalChainOverrideStore inner, int ttl, Clock clock) {
        return new CachedApprovalChainOverrideStore(
                inner,
                Caches.<ApprovalChainOverride>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ApprovalChainOverride> findApprovalChainOverrides(ApprovalChainOverrideStore store, ApprovalChainOverrideQuery query) {
        return query.apply(store.list());
    }
}
