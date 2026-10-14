package com.acme.finance.leasing.paymentschedule.scheduleslot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledPaymentScheduleScoreStores {
    private ScheduledPaymentScheduleScoreStores() {}

    public static ScheduledPaymentScheduleScoreStore newMemoryScheduledPaymentScheduleScoreStore() {
        return new MemoryScheduledPaymentScheduleScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledPaymentScheduleScoreStore newCachedScheduledPaymentScheduleScoreStore(ScheduledPaymentScheduleScoreStore inner, int ttl, Clock clock) {
        return new CachedScheduledPaymentScheduleScoreStore(
                inner,
                Caches.<ScheduledPaymentScheduleScore>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledPaymentScheduleScore> findScheduledPaymentScheduleScores(ScheduledPaymentScheduleScoreStore store, ScheduledPaymentScheduleScoreQuery query) {
        return query.apply(store.list());
    }
}
