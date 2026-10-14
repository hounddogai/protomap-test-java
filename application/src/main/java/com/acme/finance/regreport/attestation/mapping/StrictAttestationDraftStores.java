package com.acme.finance.regreport.attestation.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictAttestationDraftStores {
    private StrictAttestationDraftStores() {}

    public static StrictAttestationDraftStore newMemoryStrictAttestationDraftStore() {
        return new MemoryStrictAttestationDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictAttestationDraftStore newCachedStrictAttestationDraftStore(StrictAttestationDraftStore inner, int ttl, Clock clock) {
        return new CachedStrictAttestationDraftStore(
                inner,
                Caches.<StrictAttestationDraft>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<StrictAttestationDraft> findStrictAttestationDrafts(StrictAttestationDraftStore store, StrictAttestationDraftQuery query) {
        return query.apply(store.list());
    }
}
