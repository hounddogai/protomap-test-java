package com.acme.finance.spendctl.purchasecard.cardscore;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PurchaseCardForecastStores {
    private PurchaseCardForecastStores() {}

    public static PurchaseCardForecastStore newMemoryPurchaseCardForecastStore() {
        return new MemoryPurchaseCardForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static PurchaseCardForecastStore newCachedPurchaseCardForecastStore(PurchaseCardForecastStore inner, int ttl, Clock clock) {
        return new CachedPurchaseCardForecastStore(
                inner,
                Caches.<PurchaseCardForecast>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PurchaseCardForecast> findPurchaseCardForecasts(PurchaseCardForecastStore store, PurchaseCardForecastQuery query) {
        return query.apply(store.list());
    }
}
