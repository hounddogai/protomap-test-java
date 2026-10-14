package com.acme.finance.spendctl.approvalchain.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ApprovalChainProfileStores {
    private ApprovalChainProfileStores() {}

    public static ApprovalChainProfileStore newMemoryApprovalChainProfileStore() {
        return new MemoryApprovalChainProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static ApprovalChainProfileStore newCachedApprovalChainProfileStore(ApprovalChainProfileStore inner, int ttl, Clock clock) {
        return new CachedApprovalChainProfileStore(
                inner,
                Caches.<ApprovalChainProfile>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ApprovalChainProfile> findApprovalChainProfiles(ApprovalChainProfileStore store, ApprovalChainProfileQuery query) {
        return query.apply(store.list());
    }
}
