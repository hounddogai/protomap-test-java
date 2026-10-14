package com.acme.finance.spendctl.approvalchain.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualApprovalChainClaimStores {
    private ManualApprovalChainClaimStores() {}

    public static ManualApprovalChainClaimStore newMemoryManualApprovalChainClaimStore() {
        return new MemoryManualApprovalChainClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualApprovalChainClaimStore newCachedManualApprovalChainClaimStore(ManualApprovalChainClaimStore inner, int ttl, Clock clock) {
        return new CachedManualApprovalChainClaimStore(
                inner,
                Caches.<ManualApprovalChainClaim>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ManualApprovalChainClaim> findManualApprovalChainClaims(ManualApprovalChainClaimStore store, ManualApprovalChainClaimQuery query) {
        return query.apply(store.list());
    }
}
