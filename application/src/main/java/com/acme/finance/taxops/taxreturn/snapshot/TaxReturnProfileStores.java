package com.acme.finance.taxops.taxreturn.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxReturnProfileStores {
    private TaxReturnProfileStores() {}

    public static TaxReturnProfileStore newMemoryTaxReturnProfileStore() {
        return new MemoryTaxReturnProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxReturnProfileStore newCachedTaxReturnProfileStore(TaxReturnProfileStore inner, int ttl, Clock clock) {
        return new CachedTaxReturnProfileStore(inner, Caches.<TaxReturnProfile>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<TaxReturnProfile> findTaxReturnProfiles(TaxReturnProfileStore store, TaxReturnProfileQuery query) {
        return query.apply(store.list());
    }
}
