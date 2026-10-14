package com.acme.finance.leasing.paymentschedule.schedulerequest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredPaymentScheduleRollupStores {
    private TieredPaymentScheduleRollupStores() {}

    public static TieredPaymentScheduleRollupStore newMemoryTieredPaymentScheduleRollupStore() {
        return new MemoryTieredPaymentScheduleRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredPaymentScheduleRollupStore newCachedTieredPaymentScheduleRollupStore(TieredPaymentScheduleRollupStore inner, int ttl, Clock clock) {
        return new CachedTieredPaymentScheduleRollupStore(
                inner,
                Caches.<TieredPaymentScheduleRollup>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<TieredPaymentScheduleRollup> findTieredPaymentScheduleRollups(TieredPaymentScheduleRollupStore store, TieredPaymentScheduleRollupQuery query) {
        return query.apply(store.list());
    }
}
