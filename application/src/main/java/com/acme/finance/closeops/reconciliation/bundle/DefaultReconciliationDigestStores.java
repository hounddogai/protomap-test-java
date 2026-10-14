package com.acme.finance.closeops.reconciliation.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultReconciliationDigestStores {
    private DefaultReconciliationDigestStores() {}

    public static DefaultReconciliationDigestStore newMemoryDefaultReconciliationDigestStore() {
        return new MemoryDefaultReconciliationDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultReconciliationDigestStore newCachedDefaultReconciliationDigestStore(DefaultReconciliationDigestStore inner, int ttl, Clock clock) {
        return new CachedDefaultReconciliationDigestStore(
                inner,
                Caches.<DefaultReconciliationDigest>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<DefaultReconciliationDigest> findDefaultReconciliationDigests(DefaultReconciliationDigestStore store, DefaultReconciliationDigestQuery query) {
        return query.apply(store.list());
    }
}
