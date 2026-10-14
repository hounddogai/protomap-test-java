package com.acme.finance.spendctl.receipt.receiptagreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReceiptMappingStores {
    private ReceiptMappingStores() {}

    public static ReceiptMappingStore newMemoryReceiptMappingStore() {
        return new MemoryReceiptMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReceiptMappingStore newCachedReceiptMappingStore(ReceiptMappingStore inner, int ttl, Clock clock) {
        return new CachedReceiptMappingStore(inner, Caches.<ReceiptMapping>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ReceiptMapping> findReceiptMappings(ReceiptMappingStore store, ReceiptMappingQuery query) {
        return query.apply(store.list());
    }
}
