package com.acme.finance.leasing.paymentschedule.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryPaymentScheduleRollupStores {
    private PrimaryPaymentScheduleRollupStores() {}

    public static PrimaryPaymentScheduleRollupStore newMemoryPrimaryPaymentScheduleRollupStore() {
        return new MemoryPrimaryPaymentScheduleRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryPaymentScheduleRollupStore newCachedPrimaryPaymentScheduleRollupStore(PrimaryPaymentScheduleRollupStore inner, int ttl, Clock clock) {
        return new CachedPrimaryPaymentScheduleRollupStore(
                inner,
                Caches.<PrimaryPaymentScheduleRollup>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryPaymentScheduleRollup> findPrimaryPaymentScheduleRollups(PrimaryPaymentScheduleRollupStore store, PrimaryPaymentScheduleRollupQuery query) {
        return query.apply(store.list());
    }
}
