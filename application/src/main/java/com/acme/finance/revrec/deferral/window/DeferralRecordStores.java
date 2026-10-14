package com.acme.finance.revrec.deferral.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DeferralRecordStores {
    private DeferralRecordStores() {}

    public static DeferralRecordStore newMemoryDeferralRecordStore() {
        return new MemoryDeferralRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static DeferralRecordStore newCachedDeferralRecordStore(DeferralRecordStore inner, int ttl, Clock clock) {
        return new CachedDeferralRecordStore(inner, Caches.<DeferralRecord>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<DeferralRecord> findDeferralRecords(DeferralRecordStore store, DeferralRecordQuery query) {
        return query.apply(store.list());
    }
}
