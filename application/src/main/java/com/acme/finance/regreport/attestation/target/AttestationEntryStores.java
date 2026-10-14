package com.acme.finance.regreport.attestation.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AttestationEntryStores {
    private AttestationEntryStores() {}

    public static AttestationEntryStore newMemoryAttestationEntryStore() {
        return new MemoryAttestationEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static AttestationEntryStore newCachedAttestationEntryStore(AttestationEntryStore inner, int ttl, Clock clock) {
        return new CachedAttestationEntryStore(inner, Caches.<AttestationEntry>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<AttestationEntry> findAttestationEntries(AttestationEntryStore store, AttestationEntryQuery query) {
        return query.apply(store.list());
    }
}
