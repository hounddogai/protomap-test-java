package com.acme.finance.spendctl.receipt.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReceiptBundleStores {
    private ReceiptBundleStores() {}

    public static ReceiptBundleStore newMemoryReceiptBundleStore() {
        return new MemoryReceiptBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReceiptBundleStore newCachedReceiptBundleStore(ReceiptBundleStore inner, int ttl, Clock clock) {
        return new CachedReceiptBundleStore(inner, Caches.<ReceiptBundle>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ReceiptBundle> findReceiptBundles(ReceiptBundleStore store, ReceiptBundleQuery query) {
        return query.apply(store.list());
    }
}
