package com.acme.finance.spendctl.receipt.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReceiptManifestStores {
    private ReceiptManifestStores() {}

    public static ReceiptManifestStore newMemoryReceiptManifestStore() {
        return new MemoryReceiptManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReceiptManifestStore newCachedReceiptManifestStore(ReceiptManifestStore inner, int ttl, Clock clock) {
        return new CachedReceiptManifestStore(inner, Caches.<ReceiptManifest>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ReceiptManifest> findReceiptManifests(ReceiptManifestStore store, ReceiptManifestQuery query) {
        return query.apply(store.list());
    }
}
