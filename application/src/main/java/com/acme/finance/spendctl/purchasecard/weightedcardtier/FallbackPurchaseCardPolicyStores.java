package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackPurchaseCardPolicyStores {
    private FallbackPurchaseCardPolicyStores() {}

    public static FallbackPurchaseCardPolicyStore newMemoryFallbackPurchaseCardPolicyStore() {
        return new MemoryFallbackPurchaseCardPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackPurchaseCardPolicyStore newCachedFallbackPurchaseCardPolicyStore(FallbackPurchaseCardPolicyStore inner, int ttl, Clock clock) {
        return new CachedFallbackPurchaseCardPolicyStore(
                inner,
                Caches.<FallbackPurchaseCardPolicy>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<FallbackPurchaseCardPolicy> findFallbackPurchaseCardPolicies(FallbackPurchaseCardPolicyStore store, FallbackPurchaseCardPolicyQuery query) {
        return query.apply(store.list());
    }
}
