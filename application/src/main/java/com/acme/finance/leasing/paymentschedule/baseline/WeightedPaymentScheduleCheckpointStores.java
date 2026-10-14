package com.acme.finance.leasing.paymentschedule.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedPaymentScheduleCheckpointStores {
    private WeightedPaymentScheduleCheckpointStores() {}

    public static WeightedPaymentScheduleCheckpointStore newMemoryWeightedPaymentScheduleCheckpointStore() {
        return new MemoryWeightedPaymentScheduleCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedPaymentScheduleCheckpointStore newCachedWeightedPaymentScheduleCheckpointStore(WeightedPaymentScheduleCheckpointStore inner, int ttl, Clock clock) {
        return new CachedWeightedPaymentScheduleCheckpointStore(
                inner,
                Caches.<WeightedPaymentScheduleCheckpoint>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<WeightedPaymentScheduleCheckpoint> findWeightedPaymentScheduleCheckpoints(WeightedPaymentScheduleCheckpointStore store, WeightedPaymentScheduleCheckpointQuery query) {
        return query.apply(store.list());
    }
}
