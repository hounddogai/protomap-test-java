package com.acme.finance.regreport.attestation.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AttestationQuotaStores {
    private AttestationQuotaStores() {}

    public static AttestationQuotaStore newMemoryAttestationQuotaStore() {
        return new MemoryAttestationQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static AttestationQuotaStore newCachedAttestationQuotaStore(AttestationQuotaStore inner, int ttl, Clock clock) {
        return new CachedAttestationQuotaStore(inner, Caches.<AttestationQuota>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<AttestationQuota> findAttestationQuotas(AttestationQuotaStore store, AttestationQuotaQuery query) {
        return query.apply(store.list());
    }
}
