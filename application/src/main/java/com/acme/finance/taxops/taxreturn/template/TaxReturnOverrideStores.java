package com.acme.finance.taxops.taxreturn.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxReturnOverrideStores {
    private TaxReturnOverrideStores() {}

    public static TaxReturnOverrideStore newMemoryTaxReturnOverrideStore() {
        return new MemoryTaxReturnOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxReturnOverrideStore newCachedTaxReturnOverrideStore(TaxReturnOverrideStore inner, int ttl, Clock clock) {
        return new CachedTaxReturnOverrideStore(inner, Caches.<TaxReturnOverride>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<TaxReturnOverride> findTaxReturnOverrides(TaxReturnOverrideStore store, TaxReturnOverrideQuery query) {
        return query.apply(store.list());
    }
}
