package com.acme.finance.taxops.provision.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ProvisionAgreementStores {
    private ProvisionAgreementStores() {}

    public static ProvisionAgreementStore newMemoryProvisionAgreementStore() {
        return new MemoryProvisionAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static ProvisionAgreementStore newCachedProvisionAgreementStore(ProvisionAgreementStore inner, int ttl, Clock clock) {
        return new CachedProvisionAgreementStore(inner, Caches.<ProvisionAgreement>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ProvisionAgreement> findProvisionAgreements(ProvisionAgreementStore store, ProvisionAgreementQuery query) {
        return query.apply(store.list());
    }
}
