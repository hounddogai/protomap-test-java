package com.acme.finance.taxops.provision.provisionsummary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultProvisionPreferenceStores {
    private DefaultProvisionPreferenceStores() {}

    public static DefaultProvisionPreferenceStore newMemoryDefaultProvisionPreferenceStore() {
        return new MemoryDefaultProvisionPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultProvisionPreferenceStore newCachedDefaultProvisionPreferenceStore(DefaultProvisionPreferenceStore inner, int ttl, Clock clock) {
        return new CachedDefaultProvisionPreferenceStore(
                inner,
                Caches.<DefaultProvisionPreference>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<DefaultProvisionPreference> findDefaultProvisionPreferences(DefaultProvisionPreferenceStore store, DefaultProvisionPreferenceQuery query) {
        return query.apply(store.list());
    }
}
