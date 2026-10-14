package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultCommitmentForecastStores {
    private DefaultCommitmentForecastStores() {}

    public static DefaultCommitmentForecastStore newMemoryDefaultCommitmentForecastStore() {
        return new MemoryDefaultCommitmentForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultCommitmentForecastStore newCachedDefaultCommitmentForecastStore(DefaultCommitmentForecastStore inner, int ttl, Clock clock) {
        return new CachedDefaultCommitmentForecastStore(
                inner,
                Caches.<DefaultCommitmentForecast>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<DefaultCommitmentForecast> findDefaultCommitmentForecasts(DefaultCommitmentForecastStore store, DefaultCommitmentForecastQuery query) {
        return query.apply(store.list());
    }
}
