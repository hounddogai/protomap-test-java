package com.acme.finance.leasing.paymentschedule.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyPaymentScheduleReservationStores {
    private LegacyPaymentScheduleReservationStores() {}

    public static LegacyPaymentScheduleReservationStore newMemoryLegacyPaymentScheduleReservationStore() {
        return new MemoryLegacyPaymentScheduleReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyPaymentScheduleReservationStore newCachedLegacyPaymentScheduleReservationStore(LegacyPaymentScheduleReservationStore inner, int ttl, Clock clock) {
        return new CachedLegacyPaymentScheduleReservationStore(
                inner,
                Caches.<LegacyPaymentScheduleReservation>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<LegacyPaymentScheduleReservation> findLegacyPaymentScheduleReservations(LegacyPaymentScheduleReservationStore store, LegacyPaymentScheduleReservationQuery query) {
        return query.apply(store.list());
    }
}
