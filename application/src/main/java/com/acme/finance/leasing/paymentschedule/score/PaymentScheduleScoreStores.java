package com.acme.finance.leasing.paymentschedule.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PaymentScheduleScoreStores {
    private PaymentScheduleScoreStores() {}

    public static PaymentScheduleScoreStore newMemoryPaymentScheduleScoreStore() {
        return new MemoryPaymentScheduleScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static PaymentScheduleScoreStore newCachedPaymentScheduleScoreStore(PaymentScheduleScoreStore inner, int ttl, Clock clock) {
        return new CachedPaymentScheduleScoreStore(
                inner,
                Caches.<PaymentScheduleScore>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PaymentScheduleScore> findPaymentScheduleScores(PaymentScheduleScoreStore store, PaymentScheduleScoreQuery query) {
        return query.apply(store.list());
    }
}
