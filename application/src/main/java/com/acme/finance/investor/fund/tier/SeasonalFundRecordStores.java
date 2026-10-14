package com.acme.finance.investor.fund.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalFundRecordStores {
    private SeasonalFundRecordStores() {}

    public static SeasonalFundRecordStore newMemorySeasonalFundRecordStore() {
        return new MemorySeasonalFundRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalFundRecordStore newCachedSeasonalFundRecordStore(SeasonalFundRecordStore inner, int ttl, Clock clock) {
        return new CachedSeasonalFundRecordStore(inner, Caches.<SeasonalFundRecord>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<SeasonalFundRecord> findSeasonalFundRecords(SeasonalFundRecordStore store, SeasonalFundRecordQuery query) {
        return query.apply(store.list());
    }
}
