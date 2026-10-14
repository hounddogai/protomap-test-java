package com.acme.finance.investor.fund.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FundScheduleStores {
    private FundScheduleStores() {}

    public static FundScheduleStore newMemoryFundScheduleStore() {
        return new MemoryFundScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static FundScheduleStore newCachedFundScheduleStore(FundScheduleStore inner, int ttl, Clock clock) {
        return new CachedFundScheduleStore(inner, Caches.<FundSchedule>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<FundSchedule> findFundSchedules(FundScheduleStore store, FundScheduleQuery query) {
        return query.apply(store.list());
    }
}
