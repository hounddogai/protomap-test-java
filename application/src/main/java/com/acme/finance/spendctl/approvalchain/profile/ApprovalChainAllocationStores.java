package com.acme.finance.spendctl.approvalchain.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ApprovalChainAllocationStores {
    private ApprovalChainAllocationStores() {}

    public static ApprovalChainAllocationStore newMemoryApprovalChainAllocationStore() {
        return new MemoryApprovalChainAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static ApprovalChainAllocationStore newCachedApprovalChainAllocationStore(ApprovalChainAllocationStore inner, int ttl, Clock clock) {
        return new CachedApprovalChainAllocationStore(
                inner,
                Caches.<ApprovalChainAllocation>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ApprovalChainAllocation> findApprovalChainAllocations(ApprovalChainAllocationStore store, ApprovalChainAllocationQuery query) {
        return query.apply(store.list());
    }
}
