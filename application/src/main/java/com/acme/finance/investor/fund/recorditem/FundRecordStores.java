package com.acme.finance.investor.fund.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FundRecordStores {
    private FundRecordStores() {}

    public static FundRecordStore newMemoryFundRecordStore() {
        return new MemoryFundRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static FundRecordStore newCachedFundRecordStore(FundRecordStore inner, int ttl, Clock clock) {
        return new CachedFundRecordStore(inner, Caches.<FundRecord>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<FundRecord> findFundRecords(FundRecordStore store, FundRecordQuery query) {
        return query.apply(store.list());
    }
}
