package com.acme.finance.spendctl.purchasecard.cardtier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PurchaseCardDigestStores {
    private PurchaseCardDigestStores() {}

    public static PurchaseCardDigestStore newMemoryPurchaseCardDigestStore() {
        return new MemoryPurchaseCardDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static PurchaseCardDigestStore newCachedPurchaseCardDigestStore(PurchaseCardDigestStore inner, int ttl, Clock clock) {
        return new CachedPurchaseCardDigestStore(inner, Caches.<PurchaseCardDigest>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<PurchaseCardDigest> findPurchaseCardDigests(PurchaseCardDigestStore store, PurchaseCardDigestQuery query) {
        return query.apply(store.list());
    }
}
