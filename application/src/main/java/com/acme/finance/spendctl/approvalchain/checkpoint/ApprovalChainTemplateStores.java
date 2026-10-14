package com.acme.finance.spendctl.approvalchain.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ApprovalChainTemplateStores {
    private ApprovalChainTemplateStores() {}

    public static ApprovalChainTemplateStore newMemoryApprovalChainTemplateStore() {
        return new MemoryApprovalChainTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static ApprovalChainTemplateStore newCachedApprovalChainTemplateStore(ApprovalChainTemplateStore inner, int ttl, Clock clock) {
        return new CachedApprovalChainTemplateStore(
                inner,
                Caches.<ApprovalChainTemplate>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ApprovalChainTemplate> findApprovalChainTemplates(ApprovalChainTemplateStore store, ApprovalChainTemplateQuery query) {
        return query.apply(store.list());
    }
}
