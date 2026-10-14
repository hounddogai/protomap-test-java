package com.acme.finance.spendctl.approvalchain.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledApprovalChainProfileStores {
    private ScheduledApprovalChainProfileStores() {}

    public static ScheduledApprovalChainProfileStore newMemoryScheduledApprovalChainProfileStore() {
        return new MemoryScheduledApprovalChainProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledApprovalChainProfileStore newCachedScheduledApprovalChainProfileStore(ScheduledApprovalChainProfileStore inner, int ttl, Clock clock) {
        return new CachedScheduledApprovalChainProfileStore(
                inner,
                Caches.<ScheduledApprovalChainProfile>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledApprovalChainProfile> findScheduledApprovalChainProfiles(ScheduledApprovalChainProfileStore store, ScheduledApprovalChainProfileQuery query) {
        return query.apply(store.list());
    }
}
