package com.acme.finance.taxops.taxlot.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxLotBundleStores {
    private TaxLotBundleStores() {}

    public static TaxLotBundleStore newMemoryTaxLotBundleStore() {
        return new MemoryTaxLotBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxLotBundleStore newCachedTaxLotBundleStore(TaxLotBundleStore inner, int ttl, Clock clock) {
        return new CachedTaxLotBundleStore(inner, Caches.<TaxLotBundle>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<TaxLotBundle> findTaxLotBundles(TaxLotBundleStore store, TaxLotBundleQuery query) {
        return query.apply(store.list());
    }
}
