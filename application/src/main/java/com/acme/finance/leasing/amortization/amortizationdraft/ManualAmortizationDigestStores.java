package com.acme.finance.leasing.amortization.amortizationdraft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualAmortizationDigestStores {
    private ManualAmortizationDigestStores() {}

    public static ManualAmortizationDigestStore newMemoryManualAmortizationDigestStore() {
        return new MemoryManualAmortizationDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualAmortizationDigestStore newCachedManualAmortizationDigestStore(ManualAmortizationDigestStore inner, int ttl, Clock clock) {
        return new CachedManualAmortizationDigestStore(
                inner,
                Caches.<ManualAmortizationDigest>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ManualAmortizationDigest> findManualAmortizationDigests(ManualAmortizationDigestStore store, ManualAmortizationDigestQuery query) {
        return query.apply(store.list());
    }
}
