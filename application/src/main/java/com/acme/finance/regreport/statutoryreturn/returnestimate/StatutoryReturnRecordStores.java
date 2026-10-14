package com.acme.finance.regreport.statutoryreturn.returnestimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StatutoryReturnRecordStores {
    private StatutoryReturnRecordStores() {}

    public static StatutoryReturnRecordStore newMemoryStatutoryReturnRecordStore() {
        return new MemoryStatutoryReturnRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static StatutoryReturnRecordStore newCachedStatutoryReturnRecordStore(StatutoryReturnRecordStore inner, int ttl, Clock clock) {
        return new CachedStatutoryReturnRecordStore(
                inner,
                Caches.<StatutoryReturnRecord>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<StatutoryReturnRecord> findStatutoryReturnRecords(StatutoryReturnRecordStore store, StatutoryReturnRecordQuery query) {
        return query.apply(store.list());
    }
}
