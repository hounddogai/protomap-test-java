package com.acme.finance.regreport.attestation.attestationclaim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalAttestationReservationStores {
    private SeasonalAttestationReservationStores() {}

    public static SeasonalAttestationReservationStore newMemorySeasonalAttestationReservationStore() {
        return new MemorySeasonalAttestationReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalAttestationReservationStore newCachedSeasonalAttestationReservationStore(SeasonalAttestationReservationStore inner, int ttl, Clock clock) {
        return new CachedSeasonalAttestationReservationStore(
                inner,
                Caches.<SeasonalAttestationReservation>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalAttestationReservation> findSeasonalAttestationReservations(SeasonalAttestationReservationStore store, SeasonalAttestationReservationQuery query) {
        return query.apply(store.list());
    }
}
