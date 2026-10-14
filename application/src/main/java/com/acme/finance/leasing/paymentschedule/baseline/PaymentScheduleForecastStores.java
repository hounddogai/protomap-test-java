package com.acme.finance.leasing.paymentschedule.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PaymentScheduleForecastStores {
    private PaymentScheduleForecastStores() {}

    public static PaymentScheduleForecastStore newMemoryPaymentScheduleForecastStore() {
        return new MemoryPaymentScheduleForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static PaymentScheduleForecastStore newCachedPaymentScheduleForecastStore(PaymentScheduleForecastStore inner, int ttl, Clock clock) {
        return new CachedPaymentScheduleForecastStore(
                inner,
                Caches.<PaymentScheduleForecast>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PaymentScheduleForecast> findPaymentScheduleForecasts(PaymentScheduleForecastStore store, PaymentScheduleForecastQuery query) {
        return query.apply(store.list());
    }
}
