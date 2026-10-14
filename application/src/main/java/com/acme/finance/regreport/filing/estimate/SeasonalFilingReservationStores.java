package com.acme.finance.regreport.filing.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalFilingReservationStores {
    private SeasonalFilingReservationStores() {}

    public static SeasonalFilingReservationStore newMemorySeasonalFilingReservationStore() {
        return new MemorySeasonalFilingReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalFilingReservationStore newCachedSeasonalFilingReservationStore(SeasonalFilingReservationStore inner, int ttl, Clock clock) {
        return new CachedSeasonalFilingReservationStore(
                inner,
                Caches.<SeasonalFilingReservation>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalFilingReservation> findSeasonalFilingReservations(SeasonalFilingReservationStore store, SeasonalFilingReservationQuery query) {
        return query.apply(store.list());
    }
}
