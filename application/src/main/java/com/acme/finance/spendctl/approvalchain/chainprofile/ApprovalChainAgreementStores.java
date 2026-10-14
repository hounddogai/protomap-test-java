package com.acme.finance.spendctl.approvalchain.chainprofile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ApprovalChainAgreementStores {
    private ApprovalChainAgreementStores() {}

    public static ApprovalChainAgreementStore newMemoryApprovalChainAgreementStore() {
        return new MemoryApprovalChainAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static ApprovalChainAgreementStore newCachedApprovalChainAgreementStore(ApprovalChainAgreementStore inner, int ttl, Clock clock) {
        return new CachedApprovalChainAgreementStore(
                inner,
                Caches.<ApprovalChainAgreement>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ApprovalChainAgreement> findApprovalChainAgreements(ApprovalChainAgreementStore store, ApprovalChainAgreementQuery query) {
        return query.apply(store.list());
    }
}
