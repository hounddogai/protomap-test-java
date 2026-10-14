package com.acme.finance.leasing.paymentschedule.scheduleslot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalPaymentSchedulePreferenceStores {
    private RegionalPaymentSchedulePreferenceStores() {}

    public static RegionalPaymentSchedulePreferenceStore newMemoryRegionalPaymentSchedulePreferenceStore() {
        return new MemoryRegionalPaymentSchedulePreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalPaymentSchedulePreferenceStore newCachedRegionalPaymentSchedulePreferenceStore(RegionalPaymentSchedulePreferenceStore inner, int ttl, Clock clock) {
        return new CachedRegionalPaymentSchedulePreferenceStore(
                inner,
                Caches.<RegionalPaymentSchedulePreference>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RegionalPaymentSchedulePreference> findRegionalPaymentSchedulePreferences(RegionalPaymentSchedulePreferenceStore store, RegionalPaymentSchedulePreferenceQuery query) {
        return query.apply(store.list());
    }
}
