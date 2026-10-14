package com.acme.finance.taxops.provision.provisionprofile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingProvisionAgreementStores {
    private RollingProvisionAgreementStores() {}

    public static RollingProvisionAgreementStore newMemoryRollingProvisionAgreementStore() {
        return new MemoryRollingProvisionAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingProvisionAgreementStore newCachedRollingProvisionAgreementStore(RollingProvisionAgreementStore inner, int ttl, Clock clock) {
        return new CachedRollingProvisionAgreementStore(
                inner,
                Caches.<RollingProvisionAgreement>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RollingProvisionAgreement> findRollingProvisionAgreements(RollingProvisionAgreementStore store, RollingProvisionAgreementQuery query) {
        return query.apply(store.list());
    }
}
