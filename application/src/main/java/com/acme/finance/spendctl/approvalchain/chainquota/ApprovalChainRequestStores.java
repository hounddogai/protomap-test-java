package com.acme.finance.spendctl.approvalchain.chainquota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ApprovalChainRequestStores {
    private ApprovalChainRequestStores() {}

    public static ApprovalChainRequestStore newMemoryApprovalChainRequestStore() {
        return new MemoryApprovalChainRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static ApprovalChainRequestStore newCachedApprovalChainRequestStore(ApprovalChainRequestStore inner, int ttl, Clock clock) {
        return new CachedApprovalChainRequestStore(
                inner,
                Caches.<ApprovalChainRequest>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ApprovalChainRequest> findApprovalChainRequests(ApprovalChainRequestStore store, ApprovalChainRequestQuery query) {
        return query.apply(store.list());
    }
}
