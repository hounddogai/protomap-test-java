package com.acme.finance.spendctl.vendorspend.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VendorSpendReservationStores {
    private VendorSpendReservationStores() {}

    public static VendorSpendReservationStore newMemoryVendorSpendReservationStore() {
        return new MemoryVendorSpendReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static VendorSpendReservationStore newCachedVendorSpendReservationStore(VendorSpendReservationStore inner, int ttl, Clock clock) {
        return new CachedVendorSpendReservationStore(
                inner,
                Caches.<VendorSpendReservation>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<VendorSpendReservation> findVendorSpendReservations(VendorSpendReservationStore store, VendorSpendReservationQuery query) {
        return query.apply(store.list());
    }
}
