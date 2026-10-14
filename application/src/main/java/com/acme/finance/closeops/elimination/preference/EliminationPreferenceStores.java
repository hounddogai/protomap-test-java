package com.acme.finance.closeops.elimination.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class EliminationPreferenceStores {
    private EliminationPreferenceStores() {}

    public static EliminationPreferenceStore newMemoryEliminationPreferenceStore() {
        return new MemoryEliminationPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static EliminationPreferenceStore newCachedEliminationPreferenceStore(EliminationPreferenceStore inner, int ttl, Clock clock) {
        return new CachedEliminationPreferenceStore(
                inner,
                Caches.<EliminationPreference>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<EliminationPreference> findEliminationPreferences(EliminationPreferenceStore store, EliminationPreferenceQuery query) {
        return query.apply(store.list());
    }
}
