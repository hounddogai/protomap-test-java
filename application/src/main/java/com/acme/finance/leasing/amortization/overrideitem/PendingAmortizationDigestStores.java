package com.acme.finance.leasing.amortization.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingAmortizationDigestStores {
    private PendingAmortizationDigestStores() {}

    public static PendingAmortizationDigestStore newMemoryPendingAmortizationDigestStore() {
        return new MemoryPendingAmortizationDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingAmortizationDigestStore newCachedPendingAmortizationDigestStore(PendingAmortizationDigestStore inner, int ttl, Clock clock) {
        return new CachedPendingAmortizationDigestStore(
                inner,
                Caches.<PendingAmortizationDigest>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PendingAmortizationDigest> findPendingAmortizationDigests(PendingAmortizationDigestStore store, PendingAmortizationDigestQuery query) {
        return query.apply(store.list());
    }
}
