package com.acme.finance.spendctl.receipt.receiptscore;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReceiptForecastStores {
    private ReceiptForecastStores() {}

    public static ReceiptForecastStore newMemoryReceiptForecastStore() {
        return new MemoryReceiptForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReceiptForecastStore newCachedReceiptForecastStore(ReceiptForecastStore inner, int ttl, Clock clock) {
        return new CachedReceiptForecastStore(inner, Caches.<ReceiptForecast>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ReceiptForecast> findReceiptForecasts(ReceiptForecastStore store, ReceiptForecastQuery query) {
        return query.apply(store.list());
    }
}
