package com.acme.finance.regreport.attestation.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AttestationScheduleStores {
    private AttestationScheduleStores() {}

    public static AttestationScheduleStore newMemoryAttestationScheduleStore() {
        return new MemoryAttestationScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static AttestationScheduleStore newCachedAttestationScheduleStore(AttestationScheduleStore inner, int ttl, Clock clock) {
        return new CachedAttestationScheduleStore(
                inner,
                Caches.<AttestationSchedule>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<AttestationSchedule> findAttestationSchedules(AttestationScheduleStore store, AttestationScheduleQuery query) {
        return query.apply(store.list());
    }
}
