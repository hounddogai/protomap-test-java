package com.acme.finance.taxops.taxlot.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxLotTargetStores {
    private TaxLotTargetStores() {}

    public static TaxLotTargetStore newMemoryTaxLotTargetStore() {
        return new MemoryTaxLotTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxLotTargetStore newCachedTaxLotTargetStore(TaxLotTargetStore inner, int ttl, Clock clock) {
        return new CachedTaxLotTargetStore(inner, Caches.<TaxLotTarget>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<TaxLotTarget> findTaxLotTargets(TaxLotTargetStore store, TaxLotTargetQuery query) {
        return query.apply(store.list());
    }
}
