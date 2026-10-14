package com.acme.finance.spendctl.vendorspend.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalVendorSpendScheduleStores {
    private SeasonalVendorSpendScheduleStores() {}

    public static SeasonalVendorSpendScheduleStore newMemorySeasonalVendorSpendScheduleStore() {
        return new MemorySeasonalVendorSpendScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalVendorSpendScheduleStore newCachedSeasonalVendorSpendScheduleStore(SeasonalVendorSpendScheduleStore inner, int ttl, Clock clock) {
        return new CachedSeasonalVendorSpendScheduleStore(
                inner,
                Caches.<SeasonalVendorSpendSchedule>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalVendorSpendSchedule> findSeasonalVendorSpendSchedules(SeasonalVendorSpendScheduleStore store, SeasonalVendorSpendScheduleQuery query) {
        return query.apply(store.list());
    }
}
