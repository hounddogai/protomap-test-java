package com.acme.finance.taxops.taxlot.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxLotBaselineStores {
    private TaxLotBaselineStores() {}

    public static TaxLotBaselineStore newMemoryTaxLotBaselineStore() {
        return new MemoryTaxLotBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxLotBaselineStore newCachedTaxLotBaselineStore(TaxLotBaselineStore inner, int ttl, Clock clock) {
        return new CachedTaxLotBaselineStore(inner, Caches.<TaxLotBaseline>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<TaxLotBaseline> findTaxLotBaselines(TaxLotBaselineStore store, TaxLotBaselineQuery query) {
        return query.apply(store.list());
    }
}
