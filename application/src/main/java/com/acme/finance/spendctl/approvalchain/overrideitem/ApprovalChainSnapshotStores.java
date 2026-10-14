package com.acme.finance.spendctl.approvalchain.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ApprovalChainSnapshotStores {
    private ApprovalChainSnapshotStores() {}

    public static ApprovalChainSnapshotStore newMemoryApprovalChainSnapshotStore() {
        return new MemoryApprovalChainSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static ApprovalChainSnapshotStore newCachedApprovalChainSnapshotStore(ApprovalChainSnapshotStore inner, int ttl, Clock clock) {
        return new CachedApprovalChainSnapshotStore(
                inner,
                Caches.<ApprovalChainSnapshot>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ApprovalChainSnapshot> findApprovalChainSnapshots(ApprovalChainSnapshotStore store, ApprovalChainSnapshotQuery query) {
        return query.apply(store.list());
    }
}
