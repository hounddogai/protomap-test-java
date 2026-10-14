package com.acme.finance.closeops.reconciliation.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientReconciliationPreferenceStores {
    private LenientReconciliationPreferenceStores() {}

    public static LenientReconciliationPreferenceStore newMemoryLenientReconciliationPreferenceStore() {
        return new MemoryLenientReconciliationPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientReconciliationPreferenceStore newCachedLenientReconciliationPreferenceStore(LenientReconciliationPreferenceStore inner, int ttl, Clock clock) {
        return new CachedLenientReconciliationPreferenceStore(
                inner,
                Caches.<LenientReconciliationPreference>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<LenientReconciliationPreference> findLenientReconciliationPreferences(LenientReconciliationPreferenceStore store, LenientReconciliationPreferenceQuery query) {
        return query.apply(store.list());
    }
}
