package com.acme.finance.cashmgmt.forecast.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ForecastAgreementStores {
    private ForecastAgreementStores() {}

    public static ForecastAgreementStore newMemoryForecastAgreementStore() {
        return new MemoryForecastAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static ForecastAgreementStore newCachedForecastAgreementStore(ForecastAgreementStore inner, int ttl, Clock clock) {
        return new CachedForecastAgreementStore(inner, Caches.<ForecastAgreement>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ForecastAgreement> findForecastAgreements(ForecastAgreementStore store, ForecastAgreementQuery query) {
        return query.apply(store.list());
    }
}
