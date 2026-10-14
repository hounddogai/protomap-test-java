package com.acme.finance.spendctl.spendlimit.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualSpendLimitPreferenceStores {
    private ManualSpendLimitPreferenceStores() {}

    public static ManualSpendLimitPreferenceStore newMemoryManualSpendLimitPreferenceStore() {
        return new MemoryManualSpendLimitPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualSpendLimitPreferenceStore newCachedManualSpendLimitPreferenceStore(ManualSpendLimitPreferenceStore inner, int ttl, Clock clock) {
        return new CachedManualSpendLimitPreferenceStore(
                inner,
                Caches.<ManualSpendLimitPreference>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ManualSpendLimitPreference> findManualSpendLimitPreferences(ManualSpendLimitPreferenceStore store, ManualSpendLimitPreferenceQuery query) {
        return query.apply(store.list());
    }
}
