package com.acme.finance.credit.covenant.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CovenantPreferenceStores {
    private CovenantPreferenceStores() {}

    public static CovenantPreferenceStore newMemoryCovenantPreferenceStore() {
        return new MemoryCovenantPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static CovenantPreferenceStore newCachedCovenantPreferenceStore(CovenantPreferenceStore inner, int ttl, Clock clock) {
        return new CachedCovenantPreferenceStore(inner, Caches.<CovenantPreference>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<CovenantPreference> findCovenantPreferences(CovenantPreferenceStore store, CovenantPreferenceQuery query) {
        return query.apply(store.list());
    }
}
