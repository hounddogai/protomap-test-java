package com.acme.finance.spendctl.purchasecard.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PurchaseCardRecordStores {
    private PurchaseCardRecordStores() {}

    public static PurchaseCardRecordStore newMemoryPurchaseCardRecordStore() {
        return new MemoryPurchaseCardRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static PurchaseCardRecordStore newCachedPurchaseCardRecordStore(PurchaseCardRecordStore inner, int ttl, Clock clock) {
        return new CachedPurchaseCardRecordStore(inner, Caches.<PurchaseCardRecord>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<PurchaseCardRecord> findPurchaseCardRecords(PurchaseCardRecordStore store, PurchaseCardRecordQuery query) {
        return query.apply(store.list());
    }
}
