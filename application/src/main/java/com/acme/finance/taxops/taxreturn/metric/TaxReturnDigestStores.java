package com.acme.finance.taxops.taxreturn.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxReturnDigestStores {
    private TaxReturnDigestStores() {}

    public static TaxReturnDigestStore newMemoryTaxReturnDigestStore() {
        return new MemoryTaxReturnDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxReturnDigestStore newCachedTaxReturnDigestStore(TaxReturnDigestStore inner, int ttl, Clock clock) {
        return new CachedTaxReturnDigestStore(inner, Caches.<TaxReturnDigest>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<TaxReturnDigest> findTaxReturnDigests(TaxReturnDigestStore store, TaxReturnDigestQuery query) {
        return query.apply(store.list());
    }
}
