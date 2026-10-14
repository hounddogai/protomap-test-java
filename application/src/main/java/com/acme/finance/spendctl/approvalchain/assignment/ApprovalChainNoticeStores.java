package com.acme.finance.spendctl.approvalchain.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ApprovalChainNoticeStores {
    private ApprovalChainNoticeStores() {}

    public static ApprovalChainNoticeStore newMemoryApprovalChainNoticeStore() {
        return new MemoryApprovalChainNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static ApprovalChainNoticeStore newCachedApprovalChainNoticeStore(ApprovalChainNoticeStore inner, int ttl, Clock clock) {
        return new CachedApprovalChainNoticeStore(
                inner,
                Caches.<ApprovalChainNotice>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ApprovalChainNotice> findApprovalChainNotices(ApprovalChainNoticeStore store, ApprovalChainNoticeQuery query) {
        return query.apply(store.list());
    }
}
