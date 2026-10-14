package com.acme.finance.spendctl.approvalchain.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ApprovalChainCycleStores {
    private ApprovalChainCycleStores() {}

    public static ApprovalChainCycleStore newMemoryApprovalChainCycleStore() {
        return new MemoryApprovalChainCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ApprovalChainCycleStore newCachedApprovalChainCycleStore(ApprovalChainCycleStore inner, int ttl, Clock clock) {
        return new CachedApprovalChainCycleStore(inner, Caches.<ApprovalChainCycle>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ApprovalChainCycle> findApprovalChainCycles(ApprovalChainCycleStore store, ApprovalChainCycleQuery query) {
        return query.apply(store.list());
    }
}
