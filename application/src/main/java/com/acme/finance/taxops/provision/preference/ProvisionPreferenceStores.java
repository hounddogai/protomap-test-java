package com.acme.finance.taxops.provision.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ProvisionPreferenceStores {
    private ProvisionPreferenceStores() {}

    public static ProvisionPreferenceStore newMemoryProvisionPreferenceStore() {
        return new MemoryProvisionPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static ProvisionPreferenceStore newCachedProvisionPreferenceStore(ProvisionPreferenceStore inner, int ttl, Clock clock) {
        return new CachedProvisionPreferenceStore(
                inner,
                Caches.<ProvisionPreference>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ProvisionPreference> findProvisionPreferences(ProvisionPreferenceStore store, ProvisionPreferenceQuery query) {
        return query.apply(store.list());
    }
}
