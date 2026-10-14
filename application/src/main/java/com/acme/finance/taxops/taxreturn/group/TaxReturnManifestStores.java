package com.acme.finance.taxops.taxreturn.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxReturnManifestStores {
    private TaxReturnManifestStores() {}

    public static TaxReturnManifestStore newMemoryTaxReturnManifestStore() {
        return new MemoryTaxReturnManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxReturnManifestStore newCachedTaxReturnManifestStore(TaxReturnManifestStore inner, int ttl, Clock clock) {
        return new CachedTaxReturnManifestStore(inner, Caches.<TaxReturnManifest>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<TaxReturnManifest> findTaxReturnManifests(TaxReturnManifestStore store, TaxReturnManifestQuery query) {
        return query.apply(store.list());
    }
}
