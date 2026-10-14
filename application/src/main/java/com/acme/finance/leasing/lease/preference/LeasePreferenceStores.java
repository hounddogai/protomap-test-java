package com.acme.finance.leasing.lease.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LeasePreferenceStores {
    private LeasePreferenceStores() {}

    public static LeasePreferenceStore newMemoryLeasePreferenceStore() {
        return new MemoryLeasePreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static LeasePreferenceStore newCachedLeasePreferenceStore(LeasePreferenceStore inner, int ttl, Clock clock) {
        return new CachedLeasePreferenceStore(inner, Caches.<LeasePreference>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<LeasePreference> findLeasePreferences(LeasePreferenceStore store, LeasePreferenceQuery query) {
        return query.apply(store.list());
    }
}
