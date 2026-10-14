package com.acme.finance.taxops.taxreturn.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultTaxReturnRequestStores {
    private DefaultTaxReturnRequestStores() {}

    public static DefaultTaxReturnRequestStore newMemoryDefaultTaxReturnRequestStore() {
        return new MemoryDefaultTaxReturnRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultTaxReturnRequestStore newCachedDefaultTaxReturnRequestStore(DefaultTaxReturnRequestStore inner, int ttl, Clock clock) {
        return new CachedDefaultTaxReturnRequestStore(
                inner,
                Caches.<DefaultTaxReturnRequest>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<DefaultTaxReturnRequest> findDefaultTaxReturnRequests(DefaultTaxReturnRequestStore store, DefaultTaxReturnRequestQuery query) {
        return query.apply(store.list());
    }
}
