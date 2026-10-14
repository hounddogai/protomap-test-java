package com.acme.finance.spendctl.approvalchain.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveApprovalChainThresholdStores {
    private AdaptiveApprovalChainThresholdStores() {}

    public static AdaptiveApprovalChainThresholdStore newMemoryAdaptiveApprovalChainThresholdStore() {
        return new MemoryAdaptiveApprovalChainThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveApprovalChainThresholdStore newCachedAdaptiveApprovalChainThresholdStore(AdaptiveApprovalChainThresholdStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveApprovalChainThresholdStore(
                inner,
                Caches.<AdaptiveApprovalChainThreshold>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveApprovalChainThreshold> findAdaptiveApprovalChainThresholds(AdaptiveApprovalChainThresholdStore store, AdaptiveApprovalChainThresholdQuery query) {
        return query.apply(store.list());
    }
}
