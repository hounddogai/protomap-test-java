package com.acme.finance.closeops.consolidation.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ConsolidationPreferenceStores {
    private ConsolidationPreferenceStores() {}

    public static ConsolidationPreferenceStore newMemoryConsolidationPreferenceStore() {
        return new MemoryConsolidationPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static ConsolidationPreferenceStore newCachedConsolidationPreferenceStore(ConsolidationPreferenceStore inner, int ttl, Clock clock) {
        return new CachedConsolidationPreferenceStore(
                inner,
                Caches.<ConsolidationPreference>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ConsolidationPreference> findConsolidationPreferences(ConsolidationPreferenceStore store, ConsolidationPreferenceQuery query) {
        return query.apply(store.list());
    }
}
