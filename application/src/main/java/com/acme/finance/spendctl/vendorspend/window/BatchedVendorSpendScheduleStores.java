package com.acme.finance.spendctl.vendorspend.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedVendorSpendScheduleStores {
    private BatchedVendorSpendScheduleStores() {}

    public static BatchedVendorSpendScheduleStore newMemoryBatchedVendorSpendScheduleStore() {
        return new MemoryBatchedVendorSpendScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedVendorSpendScheduleStore newCachedBatchedVendorSpendScheduleStore(BatchedVendorSpendScheduleStore inner, int ttl, Clock clock) {
        return new CachedBatchedVendorSpendScheduleStore(
                inner,
                Caches.<BatchedVendorSpendSchedule>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<BatchedVendorSpendSchedule> findBatchedVendorSpendSchedules(BatchedVendorSpendScheduleStore store, BatchedVendorSpendScheduleQuery query) {
        return query.apply(store.list());
    }
}
