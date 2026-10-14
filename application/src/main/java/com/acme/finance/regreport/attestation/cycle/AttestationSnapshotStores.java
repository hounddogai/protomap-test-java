package com.acme.finance.regreport.attestation.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AttestationSnapshotStores {
    private AttestationSnapshotStores() {}

    public static AttestationSnapshotStore newMemoryAttestationSnapshotStore() {
        return new MemoryAttestationSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static AttestationSnapshotStore newCachedAttestationSnapshotStore(AttestationSnapshotStore inner, int ttl, Clock clock) {
        return new CachedAttestationSnapshotStore(
                inner,
                Caches.<AttestationSnapshot>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<AttestationSnapshot> findAttestationSnapshots(AttestationSnapshotStore store, AttestationSnapshotQuery query) {
        return query.apply(store.list());
    }
}
