package com.acme.finance.fpna.driver.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DriverPreferenceStores {
    private DriverPreferenceStores() {}

    public static DriverPreferenceStore newMemoryDriverPreferenceStore() {
        return new MemoryDriverPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static DriverPreferenceStore newCachedDriverPreferenceStore(DriverPreferenceStore inner, int ttl, Clock clock) {
        return new CachedDriverPreferenceStore(inner, Caches.<DriverPreference>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<DriverPreference> findDriverPreferences(DriverPreferenceStore store, DriverPreferenceQuery query) {
        return query.apply(store.list());
    }
}
