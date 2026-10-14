package com.acme.finance.spendctl.approvalchain.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalApprovalChainAllocationStores {
    private GlobalApprovalChainAllocationStores() {}

    public static GlobalApprovalChainAllocationStore newMemoryGlobalApprovalChainAllocationStore() {
        return new MemoryGlobalApprovalChainAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalApprovalChainAllocationStore newCachedGlobalApprovalChainAllocationStore(GlobalApprovalChainAllocationStore inner, int ttl, Clock clock) {
        return new CachedGlobalApprovalChainAllocationStore(
                inner,
                Caches.<GlobalApprovalChainAllocation>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<GlobalApprovalChainAllocation> findGlobalApprovalChainAllocations(GlobalApprovalChainAllocationStore store, GlobalApprovalChainAllocationQuery query) {
        return query.apply(store.list());
    }
}
