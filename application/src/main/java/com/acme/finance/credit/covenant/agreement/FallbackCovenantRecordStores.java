package com.acme.finance.credit.covenant.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackCovenantRecordStores {
    private FallbackCovenantRecordStores() {}

    public static FallbackCovenantRecordStore newMemoryFallbackCovenantRecordStore() {
        return new MemoryFallbackCovenantRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackCovenantRecordStore newCachedFallbackCovenantRecordStore(FallbackCovenantRecordStore inner, int ttl, Clock clock) {
        return new CachedFallbackCovenantRecordStore(
                inner,
                Caches.<FallbackCovenantRecord>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<FallbackCovenantRecord> findFallbackCovenantRecords(FallbackCovenantRecordStore store, FallbackCovenantRecordQuery query) {
        return query.apply(store.list());
    }
}
