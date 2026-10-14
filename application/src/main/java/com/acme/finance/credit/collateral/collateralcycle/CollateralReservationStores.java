package com.acme.finance.credit.collateral.collateralcycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CollateralReservationStores {
    private CollateralReservationStores() {}

    public static CollateralReservationStore newMemoryCollateralReservationStore() {
        return new MemoryCollateralReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static CollateralReservationStore newCachedCollateralReservationStore(CollateralReservationStore inner, int ttl, Clock clock) {
        return new CachedCollateralReservationStore(
                inner,
                Caches.<CollateralReservation>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<CollateralReservation> findCollateralReservations(CollateralReservationStore store, CollateralReservationQuery query) {
        return query.apply(store.list());
    }
}
