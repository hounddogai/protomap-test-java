package com.acme.finance.spendctl.receipt.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingReceiptReservationStores {
    private RollingReceiptReservationStores() {}

    public static RollingReceiptReservationStore newMemoryRollingReceiptReservationStore() {
        return new MemoryRollingReceiptReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingReceiptReservationStore newCachedRollingReceiptReservationStore(RollingReceiptReservationStore inner, int ttl, Clock clock) {
        return new CachedRollingReceiptReservationStore(
                inner,
                Caches.<RollingReceiptReservation>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RollingReceiptReservation> findRollingReceiptReservations(RollingReceiptReservationStore store, RollingReceiptReservationQuery query) {
        return query.apply(store.list());
    }
}
