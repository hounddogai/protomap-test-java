package com.acme.finance.spendctl.vendorspend.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientVendorSpendReservationStores {
    private LenientVendorSpendReservationStores() {}

    public static LenientVendorSpendReservationStore newMemoryLenientVendorSpendReservationStore() {
        return new MemoryLenientVendorSpendReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientVendorSpendReservationStore newCachedLenientVendorSpendReservationStore(LenientVendorSpendReservationStore inner, int ttl, Clock clock) {
        return new CachedLenientVendorSpendReservationStore(
                inner,
                Caches.<LenientVendorSpendReservation>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<LenientVendorSpendReservation> findLenientVendorSpendReservations(LenientVendorSpendReservationStore store, LenientVendorSpendReservationQuery query) {
        return query.apply(store.list());
    }
}
