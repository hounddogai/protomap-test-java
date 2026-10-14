package com.acme.finance.taxops.provision.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackProvisionAgreementStores {
    private FallbackProvisionAgreementStores() {}

    public static FallbackProvisionAgreementStore newMemoryFallbackProvisionAgreementStore() {
        return new MemoryFallbackProvisionAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackProvisionAgreementStore newCachedFallbackProvisionAgreementStore(FallbackProvisionAgreementStore inner, int ttl, Clock clock) {
        return new CachedFallbackProvisionAgreementStore(
                inner,
                Caches.<FallbackProvisionAgreement>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<FallbackProvisionAgreement> findFallbackProvisionAgreements(FallbackProvisionAgreementStore store, FallbackProvisionAgreementQuery query) {
        return query.apply(store.list());
    }
}
