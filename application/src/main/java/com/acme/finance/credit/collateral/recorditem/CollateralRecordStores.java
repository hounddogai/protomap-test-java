package com.acme.finance.credit.collateral.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CollateralRecordStores {
    private CollateralRecordStores() {}

    public static CollateralRecordStore newMemoryCollateralRecordStore() {
        return new MemoryCollateralRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static CollateralRecordStore newCachedCollateralRecordStore(CollateralRecordStore inner, int ttl, Clock clock) {
        return new CachedCollateralRecordStore(inner, Caches.<CollateralRecord>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<CollateralRecord> findCollateralRecords(CollateralRecordStore store, CollateralRecordQuery query) {
        return query.apply(store.list());
    }
}
