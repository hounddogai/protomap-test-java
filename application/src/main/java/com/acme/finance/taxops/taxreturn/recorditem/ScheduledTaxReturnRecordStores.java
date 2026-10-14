package com.acme.finance.taxops.taxreturn.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledTaxReturnRecordStores {
    private ScheduledTaxReturnRecordStores() {}

    public static ScheduledTaxReturnRecordStore newMemoryScheduledTaxReturnRecordStore() {
        return new MemoryScheduledTaxReturnRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledTaxReturnRecordStore newCachedScheduledTaxReturnRecordStore(ScheduledTaxReturnRecordStore inner, int ttl, Clock clock) {
        return new CachedScheduledTaxReturnRecordStore(
                inner,
                Caches.<ScheduledTaxReturnRecord>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledTaxReturnRecord> findScheduledTaxReturnRecords(ScheduledTaxReturnRecordStore store, ScheduledTaxReturnRecordQuery query) {
        return query.apply(store.list());
    }
}
