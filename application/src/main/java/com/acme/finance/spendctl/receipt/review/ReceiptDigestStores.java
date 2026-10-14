package com.acme.finance.spendctl.receipt.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReceiptDigestStores {
    private ReceiptDigestStores() {}

    public static ReceiptDigestStore newMemoryReceiptDigestStore() {
        return new MemoryReceiptDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReceiptDigestStore newCachedReceiptDigestStore(ReceiptDigestStore inner, int ttl, Clock clock) {
        return new CachedReceiptDigestStore(inner, Caches.<ReceiptDigest>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ReceiptDigest> findReceiptDigests(ReceiptDigestStore store, ReceiptDigestQuery query) {
        return query.apply(store.list());
    }
}
