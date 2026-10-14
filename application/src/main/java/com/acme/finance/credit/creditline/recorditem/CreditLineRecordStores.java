package com.acme.finance.credit.creditline.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CreditLineRecordStores {
    private CreditLineRecordStores() {}

    public static CreditLineRecordStore newMemoryCreditLineRecordStore() {
        return new MemoryCreditLineRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static CreditLineRecordStore newCachedCreditLineRecordStore(CreditLineRecordStore inner, int ttl, Clock clock) {
        return new CachedCreditLineRecordStore(inner, Caches.<CreditLineRecord>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<CreditLineRecord> findCreditLineRecords(CreditLineRecordStore store, CreditLineRecordQuery query) {
        return query.apply(store.list());
    }
}
