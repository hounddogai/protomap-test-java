package com.acme.finance.taxops.taxreturn.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxReturnBaselineStores {
    private TaxReturnBaselineStores() {}

    public static TaxReturnBaselineStore newMemoryTaxReturnBaselineStore() {
        return new MemoryTaxReturnBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxReturnBaselineStore newCachedTaxReturnBaselineStore(TaxReturnBaselineStore inner, int ttl, Clock clock) {
        return new CachedTaxReturnBaselineStore(inner, Caches.<TaxReturnBaseline>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<TaxReturnBaseline> findTaxReturnBaselines(TaxReturnBaselineStore store, TaxReturnBaselineQuery query) {
        return query.apply(store.list());
    }
}
