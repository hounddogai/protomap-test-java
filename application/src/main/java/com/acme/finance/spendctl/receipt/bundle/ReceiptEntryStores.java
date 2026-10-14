package com.acme.finance.spendctl.receipt.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReceiptEntryStores {
    private ReceiptEntryStores() {}

    public static ReceiptEntryStore newMemoryReceiptEntryStore() {
        return new MemoryReceiptEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReceiptEntryStore newCachedReceiptEntryStore(ReceiptEntryStore inner, int ttl, Clock clock) {
        return new CachedReceiptEntryStore(inner, Caches.<ReceiptEntry>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ReceiptEntry> findReceiptEntries(ReceiptEntryStore store, ReceiptEntryQuery query) {
        return query.apply(store.list());
    }
}
