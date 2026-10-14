package com.acme.finance.taxops.taxreturn.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxReturnGroupStores {
    private TaxReturnGroupStores() {}

    public static TaxReturnGroupStore newMemoryTaxReturnGroupStore() {
        return new MemoryTaxReturnGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxReturnGroupStore newCachedTaxReturnGroupStore(TaxReturnGroupStore inner, int ttl, Clock clock) {
        return new CachedTaxReturnGroupStore(inner, Caches.<TaxReturnGroup>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<TaxReturnGroup> findTaxReturnGroups(TaxReturnGroupStore store, TaxReturnGroupQuery query) {
        return query.apply(store.list());
    }
}
