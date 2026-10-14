package com.acme.finance.revrec.performanceobligation.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingPerformanceObligationAgreementStores {
    private PendingPerformanceObligationAgreementStores() {}

    public static PendingPerformanceObligationAgreementStore newMemoryPendingPerformanceObligationAgreementStore() {
        return new MemoryPendingPerformanceObligationAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingPerformanceObligationAgreementStore newCachedPendingPerformanceObligationAgreementStore(PendingPerformanceObligationAgreementStore inner, int ttl, Clock clock) {
        return new CachedPendingPerformanceObligationAgreementStore(
                inner,
                Caches.<PendingPerformanceObligationAgreement>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PendingPerformanceObligationAgreement> findPendingPerformanceObligationAgreements(PendingPerformanceObligationAgreementStore store, PendingPerformanceObligationAgreementQuery query) {
        return query.apply(store.list());
    }
}
