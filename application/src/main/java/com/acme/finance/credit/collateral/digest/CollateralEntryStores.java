package com.acme.finance.credit.collateral.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CollateralEntryStores {
    private CollateralEntryStores() {}

    public static CollateralEntryStore newMemoryCollateralEntryStore() {
        return new MemoryCollateralEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static CollateralEntryStore newCachedCollateralEntryStore(CollateralEntryStore inner, int ttl, Clock clock) {
        return new CachedCollateralEntryStore(inner, Caches.<CollateralEntry>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<CollateralEntry> findCollateralEntries(CollateralEntryStore store, CollateralEntryQuery query) {
        return query.apply(store.list());
    }
}
