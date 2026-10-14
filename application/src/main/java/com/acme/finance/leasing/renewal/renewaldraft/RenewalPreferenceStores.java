package com.acme.finance.leasing.renewal.renewaldraft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RenewalPreferenceStores {
    private RenewalPreferenceStores() {}

    public static RenewalPreferenceStore newMemoryRenewalPreferenceStore() {
        return new MemoryRenewalPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static RenewalPreferenceStore newCachedRenewalPreferenceStore(RenewalPreferenceStore inner, int ttl, Clock clock) {
        return new CachedRenewalPreferenceStore(inner, Caches.<RenewalPreference>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<RenewalPreference> findRenewalPreferences(RenewalPreferenceStore store, RenewalPreferenceQuery query) {
        return query.apply(store.list());
    }
}
