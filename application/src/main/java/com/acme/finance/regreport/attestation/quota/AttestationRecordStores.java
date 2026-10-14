package com.acme.finance.regreport.attestation.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AttestationRecordStores {
    private AttestationRecordStores() {}

    public static AttestationRecordStore newMemoryAttestationRecordStore() {
        return new MemoryAttestationRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static AttestationRecordStore newCachedAttestationRecordStore(AttestationRecordStore inner, int ttl, Clock clock) {
        return new CachedAttestationRecordStore(inner, Caches.<AttestationRecord>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<AttestationRecord> findAttestationRecords(AttestationRecordStore store, AttestationRecordQuery query) {
        return query.apply(store.list());
    }
}
