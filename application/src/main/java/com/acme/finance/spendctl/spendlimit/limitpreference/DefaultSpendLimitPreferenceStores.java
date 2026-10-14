package com.acme.finance.spendctl.spendlimit.limitpreference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultSpendLimitPreferenceStores {
    private DefaultSpendLimitPreferenceStores() {}

    public static DefaultSpendLimitPreferenceStore newMemoryDefaultSpendLimitPreferenceStore() {
        return new MemoryDefaultSpendLimitPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultSpendLimitPreferenceStore newCachedDefaultSpendLimitPreferenceStore(DefaultSpendLimitPreferenceStore inner, int ttl, Clock clock) {
        return new CachedDefaultSpendLimitPreferenceStore(
                inner,
                Caches.<DefaultSpendLimitPreference>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<DefaultSpendLimitPreference> findDefaultSpendLimitPreferences(DefaultSpendLimitPreferenceStore store, DefaultSpendLimitPreferenceQuery query) {
        return query.apply(store.list());
    }
}
