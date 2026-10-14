package com.acme.finance.taxops.taxlot.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxLotCycleStores {
    private TaxLotCycleStores() {}

    public static TaxLotCycleStore newMemoryTaxLotCycleStore() {
        return new MemoryTaxLotCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxLotCycleStore newCachedTaxLotCycleStore(TaxLotCycleStore inner, int ttl, Clock clock) {
        return new CachedTaxLotCycleStore(inner, Caches.<TaxLotCycle>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<TaxLotCycle> findTaxLotCycles(TaxLotCycleStore store, TaxLotCycleQuery query) {
        return query.apply(store.list());
    }
}
