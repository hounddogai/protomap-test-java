package com.acme.finance.credit.exposure.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedExposureRecordStores {
    private CappedExposureRecordStores() {}

    public static CappedExposureRecordStore newMemoryCappedExposureRecordStore() {
        return new MemoryCappedExposureRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedExposureRecordStore newCachedCappedExposureRecordStore(CappedExposureRecordStore inner, int ttl, Clock clock) {
        return new CachedCappedExposureRecordStore(
                inner,
                Caches.<CappedExposureRecord>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<CappedExposureRecord> findCappedExposureRecords(CappedExposureRecordStore store, CappedExposureRecordQuery query) {
        return query.apply(store.list());
    }
}
