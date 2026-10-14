package com.acme.finance.revrec.billing.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BillingPreferenceStores {
    private BillingPreferenceStores() {}

    public static BillingPreferenceStore newMemoryBillingPreferenceStore() {
        return new MemoryBillingPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static BillingPreferenceStore newCachedBillingPreferenceStore(BillingPreferenceStore inner, int ttl, Clock clock) {
        return new CachedBillingPreferenceStore(inner, Caches.<BillingPreference>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<BillingPreference> findBillingPreferences(BillingPreferenceStore store, BillingPreferenceQuery query) {
        return query.apply(store.list());
    }
}
