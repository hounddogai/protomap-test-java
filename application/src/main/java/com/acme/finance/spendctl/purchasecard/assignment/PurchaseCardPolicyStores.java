package com.acme.finance.spendctl.purchasecard.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PurchaseCardPolicyStores {
    private PurchaseCardPolicyStores() {}

    public static PurchaseCardPolicyStore newMemoryPurchaseCardPolicyStore() {
        return new MemoryPurchaseCardPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static PurchaseCardPolicyStore newCachedPurchaseCardPolicyStore(PurchaseCardPolicyStore inner, int ttl, Clock clock) {
        return new CachedPurchaseCardPolicyStore(inner, Caches.<PurchaseCardPolicy>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<PurchaseCardPolicy> findPurchaseCardPolicies(PurchaseCardPolicyStore store, PurchaseCardPolicyQuery query) {
        return query.apply(store.list());
    }
}
