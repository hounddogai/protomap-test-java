package com.acme.finance.spendctl.receipt.receiptagreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReceiptRecordStores {
    private ReceiptRecordStores() {}

    public static ReceiptRecordStore newMemoryReceiptRecordStore() {
        return new MemoryReceiptRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReceiptRecordStore newCachedReceiptRecordStore(ReceiptRecordStore inner, int ttl, Clock clock) {
        return new CachedReceiptRecordStore(inner, Caches.<ReceiptRecord>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ReceiptRecord> findReceiptRecords(ReceiptRecordStore store, ReceiptRecordQuery query) {
        return query.apply(store.list());
    }
}
