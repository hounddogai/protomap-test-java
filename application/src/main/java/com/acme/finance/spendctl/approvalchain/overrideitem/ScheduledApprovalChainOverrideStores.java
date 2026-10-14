package com.acme.finance.spendctl.approvalchain.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledApprovalChainOverrideStores {
    private ScheduledApprovalChainOverrideStores() {}

    public static ScheduledApprovalChainOverrideStore newMemoryScheduledApprovalChainOverrideStore() {
        return new MemoryScheduledApprovalChainOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledApprovalChainOverrideStore newCachedScheduledApprovalChainOverrideStore(ScheduledApprovalChainOverrideStore inner, int ttl, Clock clock) {
        return new CachedScheduledApprovalChainOverrideStore(
                inner,
                Caches.<ScheduledApprovalChainOverride>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledApprovalChainOverride> findScheduledApprovalChainOverrides(ScheduledApprovalChainOverrideStore store, ScheduledApprovalChainOverrideQuery query) {
        return query.apply(store.list());
    }
}
