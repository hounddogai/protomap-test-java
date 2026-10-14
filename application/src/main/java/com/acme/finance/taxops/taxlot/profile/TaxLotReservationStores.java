package com.acme.finance.taxops.taxlot.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxLotReservationStores {
    private TaxLotReservationStores() {}

    public static TaxLotReservationStore newMemoryTaxLotReservationStore() {
        return new MemoryTaxLotReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxLotReservationStore newCachedTaxLotReservationStore(TaxLotReservationStore inner, int ttl, Clock clock) {
        return new CachedTaxLotReservationStore(inner, Caches.<TaxLotReservation>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<TaxLotReservation> findTaxLotReservations(TaxLotReservationStore store, TaxLotReservationQuery query) {
        return query.apply(store.list());
    }
}
