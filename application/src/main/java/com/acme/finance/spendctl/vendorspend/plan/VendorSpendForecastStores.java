package com.acme.finance.spendctl.vendorspend.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VendorSpendForecastStores {
    private VendorSpendForecastStores() {}

    public static VendorSpendForecastStore newMemoryVendorSpendForecastStore() {
        return new MemoryVendorSpendForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static VendorSpendForecastStore newCachedVendorSpendForecastStore(VendorSpendForecastStore inner, int ttl, Clock clock) {
        return new CachedVendorSpendForecastStore(
                inner,
                Caches.<VendorSpendForecast>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<VendorSpendForecast> findVendorSpendForecasts(VendorSpendForecastStore store, VendorSpendForecastQuery query) {
        return query.apply(store.list());
    }
}
