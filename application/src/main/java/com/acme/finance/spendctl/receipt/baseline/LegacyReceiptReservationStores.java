package com.acme.finance.spendctl.receipt.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyReceiptReservationStores {
    private LegacyReceiptReservationStores() {}

    public static LegacyReceiptReservationStore newMemoryLegacyReceiptReservationStore() {
        return new MemoryLegacyReceiptReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyReceiptReservationStore newCachedLegacyReceiptReservationStore(LegacyReceiptReservationStore inner, int ttl, Clock clock) {
        return new CachedLegacyReceiptReservationStore(
                inner,
                Caches.<LegacyReceiptReservation>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<LegacyReceiptReservation> findLegacyReceiptReservations(LegacyReceiptReservationStore store, LegacyReceiptReservationQuery query) {
        return query.apply(store.list());
    }
}
