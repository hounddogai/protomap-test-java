package com.acme.finance.spendctl.approvalchain.chainprofile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultApprovalChainProfileStores {
    private DefaultApprovalChainProfileStores() {}

    public static DefaultApprovalChainProfileStore newMemoryDefaultApprovalChainProfileStore() {
        return new MemoryDefaultApprovalChainProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultApprovalChainProfileStore newCachedDefaultApprovalChainProfileStore(DefaultApprovalChainProfileStore inner, int ttl, Clock clock) {
        return new CachedDefaultApprovalChainProfileStore(
                inner,
                Caches.<DefaultApprovalChainProfile>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<DefaultApprovalChainProfile> findDefaultApprovalChainProfiles(DefaultApprovalChainProfileStore store, DefaultApprovalChainProfileQuery query) {
        return query.apply(store.list());
    }
}
