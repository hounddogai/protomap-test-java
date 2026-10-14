package com.acme.finance.closeops.accrual.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyAccrualPreferenceStores {
    private LegacyAccrualPreferenceStores() {}

    public static LegacyAccrualPreferenceStore newMemoryLegacyAccrualPreferenceStore() {
        return new MemoryLegacyAccrualPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyAccrualPreferenceStore newCachedLegacyAccrualPreferenceStore(LegacyAccrualPreferenceStore inner, int ttl, Clock clock) {
        return new CachedLegacyAccrualPreferenceStore(
                inner,
                Caches.<LegacyAccrualPreference>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<LegacyAccrualPreference> findLegacyAccrualPreferences(LegacyAccrualPreferenceStore store, LegacyAccrualPreferenceQuery query) {
        return query.apply(store.list());
    }
}
