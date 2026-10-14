package com.acme.finance.investor.fund.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FundReservationStores {
    private FundReservationStores() {}

    public static FundReservationStore newMemoryFundReservationStore() {
        return new MemoryFundReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static FundReservationStore newCachedFundReservationStore(FundReservationStore inner, int ttl, Clock clock) {
        return new CachedFundReservationStore(inner, Caches.<FundReservation>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<FundReservation> findFundReservations(FundReservationStore store, FundReservationQuery query) {
        return query.apply(store.list());
    }
}
