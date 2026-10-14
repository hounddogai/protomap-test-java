package com.acme.finance.spendctl.approvalchain.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ApprovalChainMappingStores {
    private ApprovalChainMappingStores() {}

    public static ApprovalChainMappingStore newMemoryApprovalChainMappingStore() {
        return new MemoryApprovalChainMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static ApprovalChainMappingStore newCachedApprovalChainMappingStore(ApprovalChainMappingStore inner, int ttl, Clock clock) {
        return new CachedApprovalChainMappingStore(
                inner,
                Caches.<ApprovalChainMapping>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ApprovalChainMapping> findApprovalChainMappings(ApprovalChainMappingStore store, ApprovalChainMappingQuery query) {
        return query.apply(store.list());
    }
}
