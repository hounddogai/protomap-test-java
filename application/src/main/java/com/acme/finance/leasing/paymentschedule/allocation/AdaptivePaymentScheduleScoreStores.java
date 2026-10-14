package com.acme.finance.leasing.paymentschedule.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptivePaymentScheduleScoreStores {
    private AdaptivePaymentScheduleScoreStores() {}

    public static AdaptivePaymentScheduleScoreStore newMemoryAdaptivePaymentScheduleScoreStore() {
        return new MemoryAdaptivePaymentScheduleScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptivePaymentScheduleScoreStore newCachedAdaptivePaymentScheduleScoreStore(AdaptivePaymentScheduleScoreStore inner, int ttl, Clock clock) {
        return new CachedAdaptivePaymentScheduleScoreStore(
                inner,
                Caches.<AdaptivePaymentScheduleScore>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<AdaptivePaymentScheduleScore> findAdaptivePaymentScheduleScores(AdaptivePaymentScheduleScoreStore store, AdaptivePaymentScheduleScoreQuery query) {
        return query.apply(store.list());
    }
}
