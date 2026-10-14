package com.acme.finance.revrec.contract.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ContractForecastStores {
    private ContractForecastStores() {}

    public static ContractForecastStore newMemoryContractForecastStore() {
        return new MemoryContractForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static ContractForecastStore newCachedContractForecastStore(ContractForecastStore inner, int ttl, Clock clock) {
        return new CachedContractForecastStore(inner, Caches.<ContractForecast>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ContractForecast> findContractForecasts(ContractForecastStore store, ContractForecastQuery query) {
        return query.apply(store.list());
    }
}
