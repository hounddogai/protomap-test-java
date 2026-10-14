package com.acme.finance.spendctl.approvalchain.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ApprovalChainCheckpointStores {
    private ApprovalChainCheckpointStores() {}

    public static ApprovalChainCheckpointStore newMemoryApprovalChainCheckpointStore() {
        return new MemoryApprovalChainCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static ApprovalChainCheckpointStore newCachedApprovalChainCheckpointStore(ApprovalChainCheckpointStore inner, int ttl, Clock clock) {
        return new CachedApprovalChainCheckpointStore(
                inner,
                Caches.<ApprovalChainCheckpoint>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ApprovalChainCheckpoint> findApprovalChainCheckpoints(ApprovalChainCheckpointStore store, ApprovalChainCheckpointQuery query) {
        return query.apply(store.list());
    }
}
