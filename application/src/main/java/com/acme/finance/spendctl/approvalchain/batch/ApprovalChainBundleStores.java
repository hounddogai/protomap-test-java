package com.acme.finance.spendctl.approvalchain.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ApprovalChainBundleStores {
    private ApprovalChainBundleStores() {}

    public static ApprovalChainBundleStore newMemoryApprovalChainBundleStore() {
        return new MemoryApprovalChainBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ApprovalChainBundleStore newCachedApprovalChainBundleStore(ApprovalChainBundleStore inner, int ttl, Clock clock) {
        return new CachedApprovalChainBundleStore(
                inner,
                Caches.<ApprovalChainBundle>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ApprovalChainBundle> findApprovalChainBundles(ApprovalChainBundleStore store, ApprovalChainBundleQuery query) {
        return query.apply(store.list());
    }
}
