package com.acme.finance.spendctl.purchasecard.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PurchaseCardPreferenceStores {
    private PurchaseCardPreferenceStores() {}

    public static PurchaseCardPreferenceStore newMemoryPurchaseCardPreferenceStore() {
        return new MemoryPurchaseCardPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static PurchaseCardPreferenceStore newCachedPurchaseCardPreferenceStore(PurchaseCardPreferenceStore inner, int ttl, Clock clock) {
        return new CachedPurchaseCardPreferenceStore(
                inner,
                Caches.<PurchaseCardPreference>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PurchaseCardPreference> findPurchaseCardPreferences(PurchaseCardPreferenceStore store, PurchaseCardPreferenceQuery query) {
        return query.apply(store.list());
    }
}
