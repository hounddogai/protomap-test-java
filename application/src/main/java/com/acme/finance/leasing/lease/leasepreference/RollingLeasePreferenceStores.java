package com.acme.finance.leasing.lease.leasepreference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingLeasePreferenceStores {
    private RollingLeasePreferenceStores() {}

    public static RollingLeasePreferenceStore newMemoryRollingLeasePreferenceStore() {
        return new MemoryRollingLeasePreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingLeasePreferenceStore newCachedRollingLeasePreferenceStore(RollingLeasePreferenceStore inner, int ttl, Clock clock) {
        return new CachedRollingLeasePreferenceStore(
                inner,
                Caches.<RollingLeasePreference>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<RollingLeasePreference> findRollingLeasePreferences(RollingLeasePreferenceStore store, RollingLeasePreferenceQuery query) {
        return query.apply(store.list());
    }
}
