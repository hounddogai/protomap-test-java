package com.acme.finance.revrec.contract.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyContractForecastStores {
    private LegacyContractForecastStores() {}

    public static LegacyContractForecastStore newMemoryLegacyContractForecastStore() {
        return new MemoryLegacyContractForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyContractForecastStore newCachedLegacyContractForecastStore(LegacyContractForecastStore inner, int ttl, Clock clock) {
        return new CachedLegacyContractForecastStore(
                inner,
                Caches.<LegacyContractForecast>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<LegacyContractForecast> findLegacyContractForecasts(LegacyContractForecastStore store, LegacyContractForecastQuery query) {
        return query.apply(store.list());
    }
}
