package com.acme.finance.revrec.billing.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BillingDigestStores {
    private BillingDigestStores() {}

    public static BillingDigestStore newMemoryBillingDigestStore() {
        return new MemoryBillingDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static BillingDigestStore newCachedBillingDigestStore(BillingDigestStore inner, int ttl, Clock clock) {
        return new CachedBillingDigestStore(inner, Caches.<BillingDigest>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<BillingDigest> findBillingDigests(BillingDigestStore store, BillingDigestQuery query) {
        return query.apply(store.list());
    }
}
