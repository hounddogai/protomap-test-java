package com.acme.finance.regreport.attestation.attestationmetric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AttestationDraftStores {
    private AttestationDraftStores() {}

    public static AttestationDraftStore newMemoryAttestationDraftStore() {
        return new MemoryAttestationDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static AttestationDraftStore newCachedAttestationDraftStore(AttestationDraftStore inner, int ttl, Clock clock) {
        return new CachedAttestationDraftStore(inner, Caches.<AttestationDraft>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<AttestationDraft> findAttestationDrafts(AttestationDraftStore store, AttestationDraftQuery query) {
        return query.apply(store.list());
    }
}
