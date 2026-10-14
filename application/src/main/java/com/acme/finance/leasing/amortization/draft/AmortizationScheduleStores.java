package com.acme.finance.leasing.amortization.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AmortizationScheduleStores {
    private AmortizationScheduleStores() {}

    public static AmortizationScheduleStore newMemoryAmortizationScheduleStore() {
        return new MemoryAmortizationScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static AmortizationScheduleStore newCachedAmortizationScheduleStore(AmortizationScheduleStore inner, int ttl, Clock clock) {
        return new CachedAmortizationScheduleStore(
                inner,
                Caches.<AmortizationSchedule>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<AmortizationSchedule> findAmortizationSchedules(AmortizationScheduleStore store, AmortizationScheduleQuery query) {
        return query.apply(store.list());
    }
}
