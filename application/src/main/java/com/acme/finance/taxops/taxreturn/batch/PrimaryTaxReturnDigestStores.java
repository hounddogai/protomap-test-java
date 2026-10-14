package com.acme.finance.taxops.taxreturn.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryTaxReturnDigestStores {
    private PrimaryTaxReturnDigestStores() {}

    public static PrimaryTaxReturnDigestStore newMemoryPrimaryTaxReturnDigestStore() {
        return new MemoryPrimaryTaxReturnDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryTaxReturnDigestStore newCachedPrimaryTaxReturnDigestStore(PrimaryTaxReturnDigestStore inner, int ttl, Clock clock) {
        return new CachedPrimaryTaxReturnDigestStore(
                inner,
                Caches.<PrimaryTaxReturnDigest>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryTaxReturnDigest> findPrimaryTaxReturnDigests(PrimaryTaxReturnDigestStore store, PrimaryTaxReturnDigestQuery query) {
        return query.apply(store.list());
    }
}
