package com.acme.finance.closeops.consolidation.consolidationprofile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalConsolidationPreferenceStores {
    private RegionalConsolidationPreferenceStores() {}

    public static RegionalConsolidationPreferenceStore newMemoryRegionalConsolidationPreferenceStore() {
        return new MemoryRegionalConsolidationPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalConsolidationPreferenceStore newCachedRegionalConsolidationPreferenceStore(RegionalConsolidationPreferenceStore inner, int ttl, Clock clock) {
        return new CachedRegionalConsolidationPreferenceStore(
                inner,
                Caches.<RegionalConsolidationPreference>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<RegionalConsolidationPreference> findRegionalConsolidationPreferences(RegionalConsolidationPreferenceStore store, RegionalConsolidationPreferenceQuery query) {
        return query.apply(store.list());
    }
}
