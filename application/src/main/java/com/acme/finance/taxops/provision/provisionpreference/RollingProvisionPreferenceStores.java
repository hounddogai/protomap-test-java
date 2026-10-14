package com.acme.finance.taxops.provision.provisionpreference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingProvisionPreferenceStores {
    private RollingProvisionPreferenceStores() {}

    public static RollingProvisionPreferenceStore newMemoryRollingProvisionPreferenceStore() {
        return new MemoryRollingProvisionPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingProvisionPreferenceStore newCachedRollingProvisionPreferenceStore(RollingProvisionPreferenceStore inner, int ttl, Clock clock) {
        return new CachedRollingProvisionPreferenceStore(
                inner,
                Caches.<RollingProvisionPreference>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RollingProvisionPreference> findRollingProvisionPreferences(RollingProvisionPreferenceStore store, RollingProvisionPreferenceQuery query) {
        return query.apply(store.list());
    }
}
