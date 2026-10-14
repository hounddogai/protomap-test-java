package com.acme.finance.spendctl.approvalchain.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ApprovalChainPreferenceStores {
    private ApprovalChainPreferenceStores() {}

    public static ApprovalChainPreferenceStore newMemoryApprovalChainPreferenceStore() {
        return new MemoryApprovalChainPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static ApprovalChainPreferenceStore newCachedApprovalChainPreferenceStore(ApprovalChainPreferenceStore inner, int ttl, Clock clock) {
        return new CachedApprovalChainPreferenceStore(
                inner,
                Caches.<ApprovalChainPreference>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ApprovalChainPreference> findApprovalChainPreferences(ApprovalChainPreferenceStore store, ApprovalChainPreferenceQuery query) {
        return query.apply(store.list());
    }
}
