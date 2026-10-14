package com.acme.finance.closeops.consolidation.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ConsolidationBundleStores {
    private ConsolidationBundleStores() {}

    public static ConsolidationBundleStore newMemoryConsolidationBundleStore() {
        return new MemoryConsolidationBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ConsolidationBundleStore newCachedConsolidationBundleStore(ConsolidationBundleStore inner, int ttl, Clock clock) {
        return new CachedConsolidationBundleStore(
                inner,
                Caches.<ConsolidationBundle>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ConsolidationBundle> findConsolidationBundles(ConsolidationBundleStore store, ConsolidationBundleQuery query) {
        return query.apply(store.list());
    }
}
