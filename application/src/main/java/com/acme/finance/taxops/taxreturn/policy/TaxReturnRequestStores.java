package com.acme.finance.taxops.taxreturn.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxReturnRequestStores {
    private TaxReturnRequestStores() {}

    public static TaxReturnRequestStore newMemoryTaxReturnRequestStore() {
        return new MemoryTaxReturnRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxReturnRequestStore newCachedTaxReturnRequestStore(TaxReturnRequestStore inner, int ttl, Clock clock) {
        return new CachedTaxReturnRequestStore(inner, Caches.<TaxReturnRequest>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<TaxReturnRequest> findTaxReturnRequests(TaxReturnRequestStore store, TaxReturnRequestQuery query) {
        return query.apply(store.list());
    }
}
