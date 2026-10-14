package com.acme.finance.spendctl.approvalchain.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ApprovalChainScheduleStores {
    private ApprovalChainScheduleStores() {}

    public static ApprovalChainScheduleStore newMemoryApprovalChainScheduleStore() {
        return new MemoryApprovalChainScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ApprovalChainScheduleStore newCachedApprovalChainScheduleStore(ApprovalChainScheduleStore inner, int ttl, Clock clock) {
        return new CachedApprovalChainScheduleStore(
                inner,
                Caches.<ApprovalChainSchedule>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ApprovalChainSchedule> findApprovalChainSchedules(ApprovalChainScheduleStore store, ApprovalChainScheduleQuery query) {
        return query.apply(store.list());
    }
}
