package com.acme.finance.cashmgmt.forecast.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryForecastAgreementStores {
    private PrimaryForecastAgreementStores() {}

    public static PrimaryForecastAgreementStore newMemoryPrimaryForecastAgreementStore() {
        return new MemoryPrimaryForecastAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryForecastAgreementStore newCachedPrimaryForecastAgreementStore(PrimaryForecastAgreementStore inner, int ttl, Clock clock) {
        return new CachedPrimaryForecastAgreementStore(
                inner,
                Caches.<PrimaryForecastAgreement>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryForecastAgreement> findPrimaryForecastAgreements(PrimaryForecastAgreementStore store, PrimaryForecastAgreementQuery query) {
        return query.apply(store.list());
    }
}
