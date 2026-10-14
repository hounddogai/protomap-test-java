package com.acme.finance.credit.covenant.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CovenantAgreementStores {
    private CovenantAgreementStores() {}

    public static CovenantAgreementStore newMemoryCovenantAgreementStore() {
        return new MemoryCovenantAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static CovenantAgreementStore newCachedCovenantAgreementStore(CovenantAgreementStore inner, int ttl, Clock clock) {
        return new CachedCovenantAgreementStore(inner, Caches.<CovenantAgreement>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<CovenantAgreement> findCovenantAgreements(CovenantAgreementStore store, CovenantAgreementQuery query) {
        return query.apply(store.list());
    }
}
