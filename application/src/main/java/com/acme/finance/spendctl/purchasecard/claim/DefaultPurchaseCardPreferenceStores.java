package com.acme.finance.spendctl.purchasecard.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultPurchaseCardPreferenceStores {
    private DefaultPurchaseCardPreferenceStores() {}

    public static DefaultPurchaseCardPreferenceStore newMemoryDefaultPurchaseCardPreferenceStore() {
        return new MemoryDefaultPurchaseCardPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultPurchaseCardPreferenceStore newCachedDefaultPurchaseCardPreferenceStore(DefaultPurchaseCardPreferenceStore inner, int ttl, Clock clock) {
        return new CachedDefaultPurchaseCardPreferenceStore(
                inner,
                Caches.<DefaultPurchaseCardPreference>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<DefaultPurchaseCardPreference> findDefaultPurchaseCardPreferences(DefaultPurchaseCardPreferenceStore store, DefaultPurchaseCardPreferenceQuery query) {
        return query.apply(store.list());
    }
}
