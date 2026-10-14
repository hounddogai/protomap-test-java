package com.acme.finance.spendctl.purchasecard.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PurchaseCardClaimStores {
    private PurchaseCardClaimStores() {}

    public static PurchaseCardClaimStore newMemoryPurchaseCardClaimStore() {
        return new MemoryPurchaseCardClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static PurchaseCardClaimStore newCachedPurchaseCardClaimStore(PurchaseCardClaimStore inner, int ttl, Clock clock) {
        return new CachedPurchaseCardClaimStore(inner, Caches.<PurchaseCardClaim>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<PurchaseCardClaim> findPurchaseCardClaims(PurchaseCardClaimStore store, PurchaseCardClaimQuery query) {
        return query.apply(store.list());
    }
}
