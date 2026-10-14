package com.acme.finance.regreport.attestation.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyAttestationPreferenceStores {
    private LegacyAttestationPreferenceStores() {}

    public static LegacyAttestationPreferenceStore newMemoryLegacyAttestationPreferenceStore() {
        return new MemoryLegacyAttestationPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyAttestationPreferenceStore newCachedLegacyAttestationPreferenceStore(LegacyAttestationPreferenceStore inner, int ttl, Clock clock) {
        return new CachedLegacyAttestationPreferenceStore(
                inner,
                Caches.<LegacyAttestationPreference>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<LegacyAttestationPreference> findLegacyAttestationPreferences(LegacyAttestationPreferenceStore store, LegacyAttestationPreferenceQuery query) {
        return query.apply(store.list());
    }
}
