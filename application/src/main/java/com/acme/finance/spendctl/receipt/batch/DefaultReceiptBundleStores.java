package com.acme.finance.spendctl.receipt.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultReceiptBundleStores {
    private DefaultReceiptBundleStores() {}

    public static DefaultReceiptBundleStore newMemoryDefaultReceiptBundleStore() {
        return new MemoryDefaultReceiptBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultReceiptBundleStore newCachedDefaultReceiptBundleStore(DefaultReceiptBundleStore inner, int ttl, Clock clock) {
        return new CachedDefaultReceiptBundleStore(
                inner,
                Caches.<DefaultReceiptBundle>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<DefaultReceiptBundle> findDefaultReceiptBundles(DefaultReceiptBundleStore store, DefaultReceiptBundleQuery query) {
        return query.apply(store.list());
    }
}
