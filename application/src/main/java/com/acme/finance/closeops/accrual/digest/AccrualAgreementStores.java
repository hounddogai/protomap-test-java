package com.acme.finance.closeops.accrual.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AccrualAgreementStores {
    private AccrualAgreementStores() {}

    public static AccrualAgreementStore newMemoryAccrualAgreementStore() {
        return new MemoryAccrualAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static AccrualAgreementStore newCachedAccrualAgreementStore(AccrualAgreementStore inner, int ttl, Clock clock) {
        return new CachedAccrualAgreementStore(inner, Caches.<AccrualAgreement>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<AccrualAgreement> findAccrualAgreements(AccrualAgreementStore store, AccrualAgreementQuery query) {
        return query.apply(store.list());
    }
}
