package com.acme.finance.leasing.paymentschedule.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryPaymentScheduleItemStores {
    private PrimaryPaymentScheduleItemStores() {}

    public static PrimaryPaymentScheduleItemStore newMemoryPrimaryPaymentScheduleItemStore() {
        return new MemoryPrimaryPaymentScheduleItemStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryPaymentScheduleItemStore newCachedPrimaryPaymentScheduleItemStore(PrimaryPaymentScheduleItemStore inner, int ttl, Clock clock) {
        return new CachedPrimaryPaymentScheduleItemStore(
                inner,
                Caches.<PrimaryPaymentScheduleItem>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryPaymentScheduleItem> findPrimaryPaymentScheduleItems(PrimaryPaymentScheduleItemStore store, PrimaryPaymentScheduleItemQuery query) {
        return query.apply(store.list());
    }
}
