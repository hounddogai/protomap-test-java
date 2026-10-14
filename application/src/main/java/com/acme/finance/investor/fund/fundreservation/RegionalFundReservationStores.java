package com.acme.finance.investor.fund.fundreservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalFundReservationStores {
    private RegionalFundReservationStores() {}

    public static RegionalFundReservationStore newMemoryRegionalFundReservationStore() {
        return new MemoryRegionalFundReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalFundReservationStore newCachedRegionalFundReservationStore(RegionalFundReservationStore inner, int ttl, Clock clock) {
        return new CachedRegionalFundReservationStore(
                inner,
                Caches.<RegionalFundReservation>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<RegionalFundReservation> findRegionalFundReservations(RegionalFundReservationStore store, RegionalFundReservationQuery query) {
        return query.apply(store.list());
    }
}
