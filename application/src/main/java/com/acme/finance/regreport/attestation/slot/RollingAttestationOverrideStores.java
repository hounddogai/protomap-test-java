package com.acme.finance.regreport.attestation.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingAttestationOverrideStores {
    private RollingAttestationOverrideStores() {}

    public static RollingAttestationOverrideStore newMemoryRollingAttestationOverrideStore() {
        return new MemoryRollingAttestationOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingAttestationOverrideStore newCachedRollingAttestationOverrideStore(RollingAttestationOverrideStore inner, int ttl, Clock clock) {
        return new CachedRollingAttestationOverrideStore(
                inner,
                Caches.<RollingAttestationOverride>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<RollingAttestationOverride> findRollingAttestationOverrides(RollingAttestationOverrideStore store, RollingAttestationOverrideQuery query) {
        return query.apply(store.list());
    }
}
