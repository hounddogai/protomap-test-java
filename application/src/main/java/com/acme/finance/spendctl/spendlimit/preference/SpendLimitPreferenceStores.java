package com.acme.finance.spendctl.spendlimit.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SpendLimitPreferenceStores {
    private SpendLimitPreferenceStores() {}

    public static SpendLimitPreferenceStore newMemorySpendLimitPreferenceStore() {
        return new MemorySpendLimitPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static SpendLimitPreferenceStore newCachedSpendLimitPreferenceStore(SpendLimitPreferenceStore inner, int ttl, Clock clock) {
        return new CachedSpendLimitPreferenceStore(
                inner,
                Caches.<SpendLimitPreference>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<SpendLimitPreference> findSpendLimitPreferences(SpendLimitPreferenceStore store, SpendLimitPreferenceQuery query) {
        return query.apply(store.list());
    }
}
