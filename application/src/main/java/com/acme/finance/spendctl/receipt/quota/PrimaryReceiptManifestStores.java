package com.acme.finance.spendctl.receipt.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryReceiptManifestStores {
    private PrimaryReceiptManifestStores() {}

    public static PrimaryReceiptManifestStore newMemoryPrimaryReceiptManifestStore() {
        return new MemoryPrimaryReceiptManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryReceiptManifestStore newCachedPrimaryReceiptManifestStore(PrimaryReceiptManifestStore inner, int ttl, Clock clock) {
        return new CachedPrimaryReceiptManifestStore(
                inner,
                Caches.<PrimaryReceiptManifest>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryReceiptManifest> findPrimaryReceiptManifests(PrimaryReceiptManifestStore store, PrimaryReceiptManifestQuery query) {
        return query.apply(store.list());
    }
}
