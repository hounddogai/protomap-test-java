package com.acme.finance.spendctl.vendorspend.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackVendorSpendForecastStores {
    private FallbackVendorSpendForecastStores() {}

    public static FallbackVendorSpendForecastStore newMemoryFallbackVendorSpendForecastStore() {
        return new MemoryFallbackVendorSpendForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackVendorSpendForecastStore newCachedFallbackVendorSpendForecastStore(FallbackVendorSpendForecastStore inner, int ttl, Clock clock) {
        return new CachedFallbackVendorSpendForecastStore(
                inner,
                Caches.<FallbackVendorSpendForecast>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<FallbackVendorSpendForecast> findFallbackVendorSpendForecasts(FallbackVendorSpendForecastStore store, FallbackVendorSpendForecastQuery query) {
        return query.apply(store.list());
    }
}
