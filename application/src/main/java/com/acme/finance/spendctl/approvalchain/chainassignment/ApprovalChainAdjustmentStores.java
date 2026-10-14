package com.acme.finance.spendctl.approvalchain.chainassignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ApprovalChainAdjustmentStores {
    private ApprovalChainAdjustmentStores() {}

    public static ApprovalChainAdjustmentStore newMemoryApprovalChainAdjustmentStore() {
        return new MemoryApprovalChainAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static ApprovalChainAdjustmentStore newCachedApprovalChainAdjustmentStore(ApprovalChainAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedApprovalChainAdjustmentStore(
                inner,
                Caches.<ApprovalChainAdjustment>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ApprovalChainAdjustment> findApprovalChainAdjustments(ApprovalChainAdjustmentStore store, ApprovalChainAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
