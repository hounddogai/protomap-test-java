package com.acme.finance.spendctl.approvalchain.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ApprovalChainRecordStores {
    private ApprovalChainRecordStores() {}

    public static ApprovalChainRecordStore newMemoryApprovalChainRecordStore() {
        return new MemoryApprovalChainRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static ApprovalChainRecordStore newCachedApprovalChainRecordStore(ApprovalChainRecordStore inner, int ttl, Clock clock) {
        return new CachedApprovalChainRecordStore(
                inner,
                Caches.<ApprovalChainRecord>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ApprovalChainRecord> findApprovalChainRecords(ApprovalChainRecordStore store, ApprovalChainRecordQuery query) {
        return query.apply(store.list());
    }
}
