package com.acme.finance.leasing.paymentschedule.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalPaymentScheduleScoreStores {
    private GlobalPaymentScheduleScoreStores() {}

    public static GlobalPaymentScheduleScoreStore newMemoryGlobalPaymentScheduleScoreStore() {
        return new MemoryGlobalPaymentScheduleScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalPaymentScheduleScoreStore newCachedGlobalPaymentScheduleScoreStore(GlobalPaymentScheduleScoreStore inner, int ttl, Clock clock) {
        return new CachedGlobalPaymentScheduleScoreStore(
                inner,
                Caches.<GlobalPaymentScheduleScore>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<GlobalPaymentScheduleScore> findGlobalPaymentScheduleScores(GlobalPaymentScheduleScoreStore store, GlobalPaymentScheduleScoreQuery query) {
        return query.apply(store.list());
    }
}
