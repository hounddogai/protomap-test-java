package com.acme.finance.revrec.performanceobligation.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalPerformanceObligationAgreementStores {
    private GlobalPerformanceObligationAgreementStores() {}

    public static GlobalPerformanceObligationAgreementStore newMemoryGlobalPerformanceObligationAgreementStore() {
        return new MemoryGlobalPerformanceObligationAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalPerformanceObligationAgreementStore newCachedGlobalPerformanceObligationAgreementStore(GlobalPerformanceObligationAgreementStore inner, int ttl, Clock clock) {
        return new CachedGlobalPerformanceObligationAgreementStore(
                inner,
                Caches.<GlobalPerformanceObligationAgreement>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<GlobalPerformanceObligationAgreement> findGlobalPerformanceObligationAgreements(GlobalPerformanceObligationAgreementStore store, GlobalPerformanceObligationAgreementQuery query) {
        return query.apply(store.list());
    }
}
