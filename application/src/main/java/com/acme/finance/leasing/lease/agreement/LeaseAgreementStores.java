package com.acme.finance.leasing.lease.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LeaseAgreementStores {
    private LeaseAgreementStores() {}

    public static LeaseAgreementStore newMemoryLeaseAgreementStore() {
        return new MemoryLeaseAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static LeaseAgreementStore newCachedLeaseAgreementStore(LeaseAgreementStore inner, int ttl, Clock clock) {
        return new CachedLeaseAgreementStore(inner, Caches.<LeaseAgreement>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<LeaseAgreement> findLeaseAgreements(LeaseAgreementStore store, LeaseAgreementQuery query) {
        return query.apply(store.list());
    }
}
