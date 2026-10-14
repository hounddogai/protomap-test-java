package com.acme.finance.spendctl.approvalchain.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ApprovalChainTierStores {
    private ApprovalChainTierStores() {}

    public static ApprovalChainTierStore newMemoryApprovalChainTierStore() {
        return new MemoryApprovalChainTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static ApprovalChainTierStore newCachedApprovalChainTierStore(ApprovalChainTierStore inner, int ttl, Clock clock) {
        return new CachedApprovalChainTierStore(inner, Caches.<ApprovalChainTier>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ApprovalChainTier> findApprovalChainTiers(ApprovalChainTierStore store, ApprovalChainTierQuery query) {
        return query.apply(store.list());
    }
}
