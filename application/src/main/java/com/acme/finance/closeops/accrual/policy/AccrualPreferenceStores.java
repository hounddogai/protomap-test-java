package com.acme.finance.closeops.accrual.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AccrualPreferenceStores {
    private AccrualPreferenceStores() {}

    public static AccrualPreferenceStore newMemoryAccrualPreferenceStore() {
        return new MemoryAccrualPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static AccrualPreferenceStore newCachedAccrualPreferenceStore(AccrualPreferenceStore inner, int ttl, Clock clock) {
        return new CachedAccrualPreferenceStore(inner, Caches.<AccrualPreference>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<AccrualPreference> findAccrualPreferences(AccrualPreferenceStore store, AccrualPreferenceQuery query) {
        return query.apply(store.list());
    }
}
