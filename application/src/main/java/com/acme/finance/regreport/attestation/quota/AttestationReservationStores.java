package com.acme.finance.regreport.attestation.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AttestationReservationStores {
    private AttestationReservationStores() {}

    public static AttestationReservationStore newMemoryAttestationReservationStore() {
        return new MemoryAttestationReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static AttestationReservationStore newCachedAttestationReservationStore(AttestationReservationStore inner, int ttl, Clock clock) {
        return new CachedAttestationReservationStore(
                inner,
                Caches.<AttestationReservation>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<AttestationReservation> findAttestationReservations(AttestationReservationStore store, AttestationReservationQuery query) {
        return query.apply(store.list());
    }
}
