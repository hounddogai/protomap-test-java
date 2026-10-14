package com.acme.finance.spendctl.approvalchain.chainquota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredApprovalChainDraftStores {
    private TieredApprovalChainDraftStores() {}

    public static TieredApprovalChainDraftStore newMemoryTieredApprovalChainDraftStore() {
        return new MemoryTieredApprovalChainDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredApprovalChainDraftStore newCachedTieredApprovalChainDraftStore(TieredApprovalChainDraftStore inner, int ttl, Clock clock) {
        return new CachedTieredApprovalChainDraftStore(
                inner,
                Caches.<TieredApprovalChainDraft>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<TieredApprovalChainDraft> findTieredApprovalChainDrafts(TieredApprovalChainDraftStore store, TieredApprovalChainDraftQuery query) {
        return query.apply(store.list());
    }
}
