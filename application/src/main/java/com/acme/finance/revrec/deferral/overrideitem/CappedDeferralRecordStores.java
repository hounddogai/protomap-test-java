package com.acme.finance.revrec.deferral.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedDeferralRecordStores {
    private CappedDeferralRecordStores() {}

    public static CappedDeferralRecordStore newMemoryCappedDeferralRecordStore() {
        return new MemoryCappedDeferralRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedDeferralRecordStore newCachedCappedDeferralRecordStore(CappedDeferralRecordStore inner, int ttl, Clock clock) {
        return new CachedCappedDeferralRecordStore(
                inner,
                Caches.<CappedDeferralRecord>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<CappedDeferralRecord> findCappedDeferralRecords(CappedDeferralRecordStore store, CappedDeferralRecordQuery query) {
        return query.apply(store.list());
    }
}
