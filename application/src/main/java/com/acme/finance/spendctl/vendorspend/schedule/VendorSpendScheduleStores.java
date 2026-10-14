package com.acme.finance.spendctl.vendorspend.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VendorSpendScheduleStores {
    private VendorSpendScheduleStores() {}

    public static VendorSpendScheduleStore newMemoryVendorSpendScheduleStore() {
        return new MemoryVendorSpendScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static VendorSpendScheduleStore newCachedVendorSpendScheduleStore(VendorSpendScheduleStore inner, int ttl, Clock clock) {
        return new CachedVendorSpendScheduleStore(
                inner,
                Caches.<VendorSpendSchedule>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<VendorSpendSchedule> findVendorSpendSchedules(VendorSpendScheduleStore store, VendorSpendScheduleQuery query) {
        return query.apply(store.list());
    }
}
