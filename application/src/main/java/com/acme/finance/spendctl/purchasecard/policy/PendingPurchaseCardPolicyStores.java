package com.acme.finance.spendctl.purchasecard.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingPurchaseCardPolicyStores {
    private PendingPurchaseCardPolicyStores() {}

    public static PendingPurchaseCardPolicyStore newMemoryPendingPurchaseCardPolicyStore() {
        return new MemoryPendingPurchaseCardPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingPurchaseCardPolicyStore newCachedPendingPurchaseCardPolicyStore(PendingPurchaseCardPolicyStore inner, int ttl, Clock clock) {
        return new CachedPendingPurchaseCardPolicyStore(
                inner,
                Caches.<PendingPurchaseCardPolicy>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PendingPurchaseCardPolicy> findPendingPurchaseCardPolicies(PendingPurchaseCardPolicyStore store, PendingPurchaseCardPolicyQuery query) {
        return query.apply(store.list());
    }
}
