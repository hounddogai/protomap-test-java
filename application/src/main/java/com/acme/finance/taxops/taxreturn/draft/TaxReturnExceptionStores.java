package com.acme.finance.taxops.taxreturn.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxReturnExceptionStores {
    private TaxReturnExceptionStores() {}

    public static TaxReturnExceptionStore newMemoryTaxReturnExceptionStore() {
        return new MemoryTaxReturnExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxReturnExceptionStore newCachedTaxReturnExceptionStore(TaxReturnExceptionStore inner, int ttl, Clock clock) {
        return new CachedTaxReturnExceptionStore(inner, Caches.<TaxReturnException>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<TaxReturnException> findTaxReturnExceptions(TaxReturnExceptionStore store, TaxReturnExceptionQuery query) {
        return query.apply(store.list());
    }
}
