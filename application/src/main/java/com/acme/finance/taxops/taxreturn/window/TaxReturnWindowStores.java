package com.acme.finance.taxops.taxreturn.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxReturnWindowStores {
    private TaxReturnWindowStores() {}

    public static TaxReturnWindowStore newMemoryTaxReturnWindowStore() {
        return new MemoryTaxReturnWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxReturnWindowStore newCachedTaxReturnWindowStore(TaxReturnWindowStore inner, int ttl, Clock clock) {
        return new CachedTaxReturnWindowStore(inner, Caches.<TaxReturnWindow>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<TaxReturnWindow> findTaxReturnWindows(TaxReturnWindowStore store, TaxReturnWindowQuery query) {
        return query.apply(store.list());
    }
}
