package com.acme.finance.spendctl.approvalchain.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ApprovalChainClaimStores {
    private ApprovalChainClaimStores() {}

    public static ApprovalChainClaimStore newMemoryApprovalChainClaimStore() {
        return new MemoryApprovalChainClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static ApprovalChainClaimStore newCachedApprovalChainClaimStore(ApprovalChainClaimStore inner, int ttl, Clock clock) {
        return new CachedApprovalChainClaimStore(inner, Caches.<ApprovalChainClaim>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ApprovalChainClaim> findApprovalChainClaims(ApprovalChainClaimStore store, ApprovalChainClaimQuery query) {
        return query.apply(store.list());
    }
}
