package com.acme.finance.leasing.renewal.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientRenewalVarianceStores {
    private LenientRenewalVarianceStores() {}

    public static LenientRenewalVarianceStore newMemoryLenientRenewalVarianceStore() {
        return new MemoryLenientRenewalVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientRenewalVarianceStore newCachedLenientRenewalVarianceStore(LenientRenewalVarianceStore inner, int ttl, Clock clock) {
        return new CachedLenientRenewalVarianceStore(
                inner,
                Caches.<LenientRenewalVariance>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<LenientRenewalVariance> findLenientRenewalVariances(LenientRenewalVarianceStore store, LenientRenewalVarianceQuery query) {
        return query.apply(store.list());
    }
}
