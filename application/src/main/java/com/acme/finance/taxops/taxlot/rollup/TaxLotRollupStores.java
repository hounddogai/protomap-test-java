package com.acme.finance.taxops.taxlot.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxLotRollupStores {
    private TaxLotRollupStores() {}

    public static TaxLotRollupStore newMemoryTaxLotRollupStore() {
        return new MemoryTaxLotRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxLotRollupStore newCachedTaxLotRollupStore(TaxLotRollupStore inner, int ttl, Clock clock) {
        return new CachedTaxLotRollupStore(inner, Caches.<TaxLotRollup>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<TaxLotRollup> findTaxLotRollups(TaxLotRollupStore store, TaxLotRollupQuery query) {
        return query.apply(store.list());
    }
}
