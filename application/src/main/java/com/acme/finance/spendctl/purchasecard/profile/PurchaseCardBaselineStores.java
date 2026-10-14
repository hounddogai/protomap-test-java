package com.acme.finance.spendctl.purchasecard.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PurchaseCardBaselineStores {
    private PurchaseCardBaselineStores() {}

    public static PurchaseCardBaselineStore newMemoryPurchaseCardBaselineStore() {
        return new MemoryPurchaseCardBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static PurchaseCardBaselineStore newCachedPurchaseCardBaselineStore(PurchaseCardBaselineStore inner, int ttl, Clock clock) {
        return new CachedPurchaseCardBaselineStore(
                inner,
                Caches.<PurchaseCardBaseline>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PurchaseCardBaseline> findPurchaseCardBaselines(PurchaseCardBaselineStore store, PurchaseCardBaselineQuery query) {
        return query.apply(store.list());
    }
}
