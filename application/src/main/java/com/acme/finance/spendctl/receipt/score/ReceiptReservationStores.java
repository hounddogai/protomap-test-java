package com.acme.finance.spendctl.receipt.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReceiptReservationStores {
    private ReceiptReservationStores() {}

    public static ReceiptReservationStore newMemoryReceiptReservationStore() {
        return new MemoryReceiptReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReceiptReservationStore newCachedReceiptReservationStore(ReceiptReservationStore inner, int ttl, Clock clock) {
        return new CachedReceiptReservationStore(inner, Caches.<ReceiptReservation>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ReceiptReservation> findReceiptReservations(ReceiptReservationStore store, ReceiptReservationQuery query) {
        return query.apply(store.list());
    }
}
