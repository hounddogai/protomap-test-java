package com.acme.finance.spendctl.receipt.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalReceiptReservationStores {
    private GlobalReceiptReservationStores() {}

    public static GlobalReceiptReservationStore newMemoryGlobalReceiptReservationStore() {
        return new MemoryGlobalReceiptReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalReceiptReservationStore newCachedGlobalReceiptReservationStore(GlobalReceiptReservationStore inner, int ttl, Clock clock) {
        return new CachedGlobalReceiptReservationStore(
                inner,
                Caches.<GlobalReceiptReservation>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<GlobalReceiptReservation> findGlobalReceiptReservations(GlobalReceiptReservationStore store, GlobalReceiptReservationQuery query) {
        return query.apply(store.list());
    }
}
