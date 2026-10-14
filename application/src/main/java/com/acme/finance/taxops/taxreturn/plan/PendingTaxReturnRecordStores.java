package com.acme.finance.taxops.taxreturn.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingTaxReturnRecordStores {
    private PendingTaxReturnRecordStores() {}

    public static PendingTaxReturnRecordStore newMemoryPendingTaxReturnRecordStore() {
        return new MemoryPendingTaxReturnRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingTaxReturnRecordStore newCachedPendingTaxReturnRecordStore(PendingTaxReturnRecordStore inner, int ttl, Clock clock) {
        return new CachedPendingTaxReturnRecordStore(
                inner,
                Caches.<PendingTaxReturnRecord>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PendingTaxReturnRecord> findPendingTaxReturnRecords(PendingTaxReturnRecordStore store, PendingTaxReturnRecordQuery query) {
        return query.apply(store.list());
    }
}
