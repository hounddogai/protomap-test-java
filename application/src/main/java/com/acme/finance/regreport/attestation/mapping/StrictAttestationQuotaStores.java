package com.acme.finance.regreport.attestation.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictAttestationQuotaStores {
    private StrictAttestationQuotaStores() {}

    public static StrictAttestationQuotaStore newMemoryStrictAttestationQuotaStore() {
        return new MemoryStrictAttestationQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictAttestationQuotaStore newCachedStrictAttestationQuotaStore(StrictAttestationQuotaStore inner, int ttl, Clock clock) {
        return new CachedStrictAttestationQuotaStore(
                inner,
                Caches.<StrictAttestationQuota>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<StrictAttestationQuota> findStrictAttestationQuotas(StrictAttestationQuotaStore store, StrictAttestationQuotaQuery query) {
        return query.apply(store.list());
    }
}
