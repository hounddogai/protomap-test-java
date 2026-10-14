package com.acme.finance.fpna.variance.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingVarianceRecordStores {
    private RollingVarianceRecordStores() {}

    public static RollingVarianceRecordStore newMemoryRollingVarianceRecordStore() {
        return new MemoryRollingVarianceRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingVarianceRecordStore newCachedRollingVarianceRecordStore(RollingVarianceRecordStore inner, int ttl, Clock clock) {
        return new CachedRollingVarianceRecordStore(
                inner,
                Caches.<RollingVarianceRecord>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<RollingVarianceRecord> findRollingVarianceRecords(RollingVarianceRecordStore store, RollingVarianceRecordQuery query) {
        return query.apply(store.list());
    }
}
