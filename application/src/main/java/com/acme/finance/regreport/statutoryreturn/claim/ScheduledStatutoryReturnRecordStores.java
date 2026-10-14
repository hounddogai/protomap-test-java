package com.acme.finance.regreport.statutoryreturn.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledStatutoryReturnRecordStores {
    private ScheduledStatutoryReturnRecordStores() {}

    public static ScheduledStatutoryReturnRecordStore newMemoryScheduledStatutoryReturnRecordStore() {
        return new MemoryScheduledStatutoryReturnRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledStatutoryReturnRecordStore newCachedScheduledStatutoryReturnRecordStore(ScheduledStatutoryReturnRecordStore inner, int ttl, Clock clock) {
        return new CachedScheduledStatutoryReturnRecordStore(
                inner,
                Caches.<ScheduledStatutoryReturnRecord>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledStatutoryReturnRecord> findScheduledStatutoryReturnRecords(ScheduledStatutoryReturnRecordStore store, ScheduledStatutoryReturnRecordQuery query) {
        return query.apply(store.list());
    }
}
