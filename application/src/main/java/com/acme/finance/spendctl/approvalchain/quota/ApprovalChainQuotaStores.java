package com.acme.finance.spendctl.approvalchain.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ApprovalChainQuotaStores {
    private ApprovalChainQuotaStores() {}

    public static ApprovalChainQuotaStore newMemoryApprovalChainQuotaStore() {
        return new MemoryApprovalChainQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static ApprovalChainQuotaStore newCachedApprovalChainQuotaStore(ApprovalChainQuotaStore inner, int ttl, Clock clock) {
        return new CachedApprovalChainQuotaStore(inner, Caches.<ApprovalChainQuota>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ApprovalChainQuota> findApprovalChainQuotas(ApprovalChainQuotaStore store, ApprovalChainQuotaQuery query) {
        return query.apply(store.list());
    }
}
