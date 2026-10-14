package com.acme.finance.regreport.attestation.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultAttestationScoreStores {
    private DefaultAttestationScoreStores() {}

    public static DefaultAttestationScoreStore newMemoryDefaultAttestationScoreStore() {
        return new MemoryDefaultAttestationScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultAttestationScoreStore newCachedDefaultAttestationScoreStore(DefaultAttestationScoreStore inner, int ttl, Clock clock) {
        return new CachedDefaultAttestationScoreStore(
                inner,
                Caches.<DefaultAttestationScore>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<DefaultAttestationScore> findDefaultAttestationScores(DefaultAttestationScoreStore store, DefaultAttestationScoreQuery query) {
        return query.apply(store.list());
    }
}
