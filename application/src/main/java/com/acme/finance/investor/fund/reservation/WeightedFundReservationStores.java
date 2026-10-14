package com.acme.finance.investor.fund.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedFundReservationStores {
    private WeightedFundReservationStores() {}

    public static WeightedFundReservationStore newMemoryWeightedFundReservationStore() {
        return new MemoryWeightedFundReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedFundReservationStore newCachedWeightedFundReservationStore(WeightedFundReservationStore inner, int ttl, Clock clock) {
        return new CachedWeightedFundReservationStore(
                inner,
                Caches.<WeightedFundReservation>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<WeightedFundReservation> findWeightedFundReservations(WeightedFundReservationStore store, WeightedFundReservationQuery query) {
        return query.apply(store.list());
    }
}
