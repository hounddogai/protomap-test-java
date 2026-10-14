package com.acme.finance.credit.covenant.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CovenantRecordStores {
    private CovenantRecordStores() {}

    public static CovenantRecordStore newMemoryCovenantRecordStore() {
        return new MemoryCovenantRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static CovenantRecordStore newCachedCovenantRecordStore(CovenantRecordStore inner, int ttl, Clock clock) {
        return new CachedCovenantRecordStore(inner, Caches.<CovenantRecord>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<CovenantRecord> findCovenantRecords(CovenantRecordStore store, CovenantRecordQuery query) {
        return query.apply(store.list());
    }
}
