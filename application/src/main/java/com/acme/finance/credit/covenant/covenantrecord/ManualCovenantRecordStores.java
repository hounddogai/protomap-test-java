package com.acme.finance.credit.covenant.covenantrecord;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualCovenantRecordStores {
    private ManualCovenantRecordStores() {}

    public static ManualCovenantRecordStore newMemoryManualCovenantRecordStore() {
        return new MemoryManualCovenantRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualCovenantRecordStore newCachedManualCovenantRecordStore(ManualCovenantRecordStore inner, int ttl, Clock clock) {
        return new CachedManualCovenantRecordStore(
                inner,
                Caches.<ManualCovenantRecord>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ManualCovenantRecord> findManualCovenantRecords(ManualCovenantRecordStore store, ManualCovenantRecordQuery query) {
        return query.apply(store.list());
    }
}
