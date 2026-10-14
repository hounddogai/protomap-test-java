package com.acme.finance.regreport.attestation.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AttestationForecastStores {
    private AttestationForecastStores() {}

    public static AttestationForecastStore newMemoryAttestationForecastStore() {
        return new MemoryAttestationForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static AttestationForecastStore newCachedAttestationForecastStore(AttestationForecastStore inner, int ttl, Clock clock) {
        return new CachedAttestationForecastStore(inner, Caches.<AttestationForecast>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<AttestationForecast> findAttestationForecasts(AttestationForecastStore store, AttestationForecastQuery query) {
        return query.apply(store.list());
    }
}
