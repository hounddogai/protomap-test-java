package com.acme.finance.spendctl.approvalchain.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedApprovalChainClaimStores {
    private WeightedApprovalChainClaimStores() {}

    public static WeightedApprovalChainClaimStore newMemoryWeightedApprovalChainClaimStore() {
        return new MemoryWeightedApprovalChainClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedApprovalChainClaimStore newCachedWeightedApprovalChainClaimStore(WeightedApprovalChainClaimStore inner, int ttl, Clock clock) {
        return new CachedWeightedApprovalChainClaimStore(
                inner,
                Caches.<WeightedApprovalChainClaim>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<WeightedApprovalChainClaim> findWeightedApprovalChainClaims(WeightedApprovalChainClaimStore store, WeightedApprovalChainClaimQuery query) {
        return query.apply(store.list());
    }
}
